package pk.qist.retailer.core

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class QistStateTest {
    @Test fun identicalReadsShareOneRequestAndCache() = runTest {
        var calls = 0
        var now = 0L
        val pending = CompletableDeferred<String>()
        val store = QistQueryStore<String, String>(this, freshnessMs = 100, clock = { now }) { calls++; pending.await() }
        val query = store.query("a")
        assertSame(query, store.query("a"))
        query.load()
        store.query("a").load()
        runCurrent()
        assertEquals(1, calls)
        assertEquals(QueryState.Loading, query.state.value)
        pending.complete("result")
        runCurrent()
        assertEquals(QueryState.Done("result"), query.state.value)
        query.load()
        runCurrent()
        assertEquals(1, calls)
        now = 101
        query.load()
        runCurrent()
        assertEquals(2, calls)
    }

    @Test fun refreshFailureKeepsDataAndAuthoritativeUpdateWins() = runTest {
        var fail = false
        val pending = CompletableDeferred<String>()
        var wait = false
        val store = QistQueryStore<String, String>(this, clock = { 0 }) {
            if (fail) throw java.io.IOException()
            if (wait) pending.await() else "first"
        }
        val q = store.query("a")
        q.load()
        runCurrent()
        fail = true
        q.refresh()
        runCurrent()
        val failure = q.state.value as QueryState.Done
        assertEquals("first", failure.data)
        assertNotNull(failure.refreshError)
        fail = false
        wait = true
        q.refresh()
        runCurrent()
        store.update("a", "authoritative")
        pending.complete("old")
        runCurrent()
        assertEquals(QueryState.Done("authoritative"), q.state.value)
    }

    @Test fun clearRetiresOldHandlesAndDistinctKeysDoNotLeak() = runTest {
        val pending = CompletableDeferred<String>()
        val store = QistQueryStore<String, String>(this, clock = { 0 }) { key -> if (key == "a") pending.await() else key }
        val a = store.query("a")
        val b = store.query("b")
        a.load()
        b.load()
        runCurrent()
        assertEquals(QueryState.Done("b"), b.state.value)
        assertEquals(QueryState.Loading, a.state.value)
        store.clear()
        pending.complete("private")
        a.load()
        runCurrent()
        assertEquals(QueryState.Disabled, a.state.value)
        assertEquals(QueryState.Disabled, b.state.value)
        assertNotSame(a, store.query("a"))
    }

    @Test fun duplicateMutationsAreIgnoredAndUnitIsSuccess() = runTest {
        val pending = CompletableDeferred<Unit>()
        var calls = 0
        val mutation = QistMutation<Unit, Unit>(this) { calls++; pending.await() }
        mutation.execute(Unit)
        mutation.execute(Unit)
        assertTrue(mutation.running)
        pending.complete(Unit)
        runCurrent()
        assertEquals(1, calls)
        assertEquals(MutationState.Done(Unit), mutation.state.value)
    }

    @Test fun formValidatesMapsServerErrorsPreservesValuesAndResets() = runTest {
        data class Values(val name: String)
        val field = QistField("name", Values::name) { m, v -> m.copy(name = v) }
        var calls = 0
        val form = QistForm(Values(""), this, setOf("name"), validate = {
            if (it.name.isBlank()) mapOf("name" to "Required") else emptyMap()
        }) { values: Values ->
            calls++
            if (values.name == "taken") throw QistRequestException(QistError("Invalid", mapOf("name" to "Already used", "other" to "Other issue")))
            Unit
        }
        form.submit()
        assertEquals(0, calls)
        assertEquals("Required", form.state.value.errors["name"])
        form.change(field, "taken")
        form.submit()
        runCurrent()
        assertEquals("taken", form.state.value.values.name)
        assertEquals("Already used", form.state.value.errors["name"])
        assertTrue(form.state.value.formError.orEmpty().contains("Other issue"))
        form.change(field, "available")
        form.submit()
        runCurrent()
        assertEquals(MutationState.Done(Unit), form.submission.value)
        form.reset()
        assertFalse(form.state.value.dirty)
        assertTrue(form.state.value.errors.isEmpty())
        assertEquals("", form.state.value.values.name)
    }
}

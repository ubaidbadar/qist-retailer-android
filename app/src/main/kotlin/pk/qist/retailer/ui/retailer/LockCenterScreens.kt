package pk.qist.retailer.ui.retailer

internal val lockCenterScreens = listOf(
    Screen(
        Route.LocksOverdue,
        "Locks · Overdue",
        "Lock Center",
        listOf(
            ActionStrip(
                Action("Overdue 4", Route.LocksOverdue),
                Action("Approve 1", Route.LocksApprove),
                Action("Waiting 1", Route.LocksWaiting),
                Action("History", Route.LocksHistory),
            ),
            Stack(
                CardGroup(
                    Entry("Imran Ali", "Tecno Spark 20 · 12 days late · Rs 9,000 · Locked", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Unlock", Route.UnlockConfirm),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
                CardGroup(
                    Entry("Ahmed Raza", "Galaxy A15 · 6 days late · Rs 8,750 · To approve", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Lock", Route.LockConfirm, primary = true),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
                CardGroup(
                    Entry("Rabia Noor", "Redmi 13C · 5 days late · Rs 6,000 · Paused to 13 Dec", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Lock", Route.LockConfirm),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
                CardGroup(
                    Entry("Kashif Mehmood", "Infinix Smart 8 · 2 days late · Rs 4,200 · In grace days", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Pause", Route.PauseLock),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
            ),
        ),
        subtitle = "All branches",
        tools = listOf(
            Action("Lock rules", Route.LockRules),
        ),
        tabs = true,
    ),
    Screen(
        Route.LocksStaff,
        "Locks · Staff (view only)",
        "Lock Center",
        listOf(
            Stack(
                Copy("Locking, unlocking and pausing need a manager or the owner."),
                CardGroup(
                    Entry("Imran Ali", "Tecno Spark 20 · 12 days late · Rs 9,000 · Locked", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
                CardGroup(
                    Entry("Ahmed Raza", "Galaxy A15 · 6 days late · Rs 8,750 · To approve", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
                CardGroup(
                    Entry("Rabia Noor", "Redmi 13C · 5 days late · Rs 6,000 · Paused to 13 Dec", Route.Contract),
                    ActionStrip(
                        Action("Call", null),
                        Action("Collect", Route.CollectAmount, primary = true),
                    ),
                ),
            ),
        ),
        subtitle = "Main Bazaar",
        tabs = true,
    ),
    Screen(
        Route.LocksApprove,
        "Locks · To approve",
        "Lock Center",
        listOf(
            ActionStrip(
                Action("Overdue 4", Route.LocksOverdue),
                Action("Approve 1", Route.LocksApprove),
                Action("Waiting 1", Route.LocksWaiting),
                Action("History", Route.LocksHistory),
            ),
            Stack(
                Copy("Qist proposes locks at 10:00 AM. Nothing locks until you approve."),
                CardGroup(
                    Entry("Ahmed Raza", "Galaxy A15 · since 10 AM · Rs 8,750 · 6 days late", Route.Contract),
                    Stack(
                        PairLine("Past grace days (3)", "Yes"),
                        PairLine("Above minimum Rs 500", "Yes"),
                        PairLine("Phone last seen", "8 min ago"),
                    ),
                    ActionStrip(
                        Action("Reject", Route.RejectLock),
                        Action("Approve", Route.LockConfirm, primary = true),
                    ),
                ),
            ),
        ),
        subtitle = "All branches",
        tools = listOf(
            Action("Lock rules", Route.LockRules),
        ),
        tabs = true,
    ),
    Screen(
        Route.LocksWaiting,
        "Locks · Waiting for phone",
        "Lock Center",
        listOf(
            ActionStrip(
                Action("Overdue 4", Route.LocksOverdue),
                Action("Approve 1", Route.LocksApprove),
                Action("Waiting 1", Route.LocksWaiting),
                Action("History", Route.LocksHistory),
            ),
            Stack(
                Copy("A command waits here until the phone comes online and confirms it."),
                CardGroup(
                    Entry("Unlock · Zain Abbas", "Realme C53 · after payment · Delivered", Route.ContractLocked),
                    Copy("Delivered 12:41 PM. Waiting for the phone to confirm."),
                    Action("Call customer", null),
                ),
            ),
        ),
        subtitle = "All branches",
        tools = listOf(
            Action("Lock rules", Route.LockRules),
        ),
        tabs = true,
    ),
    Screen(
        Route.LocksHistory,
        "Locks · History",
        "Lock Center",
        listOf(
            ActionStrip(
                Action("Overdue 4", Route.LocksOverdue),
                Action("Approve 1", Route.LocksApprove),
                Action("Waiting 1", Route.LocksWaiting),
                Action("History", Route.LocksHistory),
            ),
            Stack(
                Choices(listOf("All", "Lock", "Unlock", "Release"), 0, listOf(null, null, null, null)),
                CardGroup(
                    Entry("Zain Abbas", "Unlock · payment · 12:41 PM · Delivered", Route.Contract),
                    Entry("Imran Ali", "Lock · Bilal Ahmed · 2 Dec · Confirmed", Route.ContractLocked),
                    Entry("Sana Tariq", "Lock · withdrawn, paid first · Cancelled", Route.Contract),
                    Entry("Nadia Hussain", "Release · fully paid · 28 Nov · Confirmed", Route.ContractPaid),
                    Entry("Hina Asif", "Lock · phone unreachable · 20 Nov · Failed", Route.Contract),
                    Entry("Kashif Mehmood", "Lock · rejected by Bilal · 9 Nov · Cancelled", Route.Contract),
                ),
            ),
        ),
        subtitle = "All branches",
        tools = listOf(
            Action("Lock rules", Route.LockRules),
        ),
        tabs = true,
    ),
    Screen(
        Route.LockConfirm,
        "Lock phone · confirm",
        "Lock Ahmed's phone?",
        listOf(
            Copy("The Galaxy A15 locks as soon as it is reachable. It unlocks when the overdue amount is paid. Emergency calls keep working."),
            Stack(
                PairLine("Overdue", "Rs 8,750 · 6 days"),
                PairLine("Lock screen shows", "Main Bazaar number"),
            ),
            Field("Reason", "No payment and no answer on calls", ""),
            ActionStrip(
                Action("Back", Route.LocksOverdue),
                Action("Lock phone", Route.LocksWaiting, primary = true),
            ),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.RejectLock,
        "Reject proposed lock",
        "Don't lock this phone?",
        listOf(
            Copy("The proposed lock for Ahmed Raza is cancelled and the reason is saved in history."),
            Field("Reason", "", "e.g. Customer is on the way to pay"),
            ActionStrip(
                Action("Back", Route.LocksApprove),
                Action("Reject lock", Route.LocksApprove, primary = true),
            ),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.UnlockConfirm,
        "Unlock phone · confirm",
        "Unlock Imran's phone?",
        listOf(
            Copy("The Tecno Spark 20 unlocks when it next receives the command. Rs 9,000 is still overdue."),
            Field("Reason", "", "e.g. Paid half, rest on Monday"),
            ActionStrip(
                Action("Back", Route.LocksOverdue),
                Action("Unlock phone", Route.LocksWaiting, primary = true),
            ),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.PauseLock,
        "Promise to pay · pause lock",
        "Promise to pay",
        listOf(
            Copy("Kashif's phone will not be locked automatically until this date. A lock waiting to go out is withdrawn."),
            Choices(listOf("3 days", "7 days", "Pick date"), 0, listOf(null, null, null)),
            Field("No automatic lock until", "13 Dec 2026", ""),
            Field("What did they promise?", "Will pay Rs 4,200 on salary day", ""),
            Action("Pause automatic lock", Route.LocksOverdue, primary = true),
        ),
        presentation = Presentation.Sheet,
    ),
)

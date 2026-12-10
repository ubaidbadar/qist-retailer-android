package pk.qist.retailer.ui.retailer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*

internal enum class Kind { Column, Row, Text, Space, Icon, Control }
internal enum class Align { Start, Center, End, Between }
internal data class Insets(val left: Float, val top: Float, val right: Float, val bottom: Float)
internal data class Style(
    val width: Float = 0f, val height: Float = 0f, val minHeight: Float = 0f, val maxWidth: Float = 0f,
    val weight: Float = 0f, val radius: Float = 0f, val gap: Float = 0f, val padding: Insets? = null,
    val background: Long = 0L, val ink: Long = 0L, val border: Long = 0L, val stroke: Float = 1f,
    val fontSize: Float = 0f, val lineHeight: Float = 0f, val boldness: Int = 0,
    val cross: Align = Align.Start, val main: Align = Align.Start, val textAlign: Align = Align.Start,
    val topMargin: Float = 0f, val centerSelf: Boolean = false, val fill: Boolean = false,
)
internal data class Part(
    val kind: Kind, val style: Style = Style(), val text: String = "", val image: Int = 0,
    val brand: Boolean = false, val heading: Boolean = false, val description: String = "",
    val control: Block? = null, val options: Choices? = null, val pick: Int = 0,
    val children: List<Part> = emptyList(),
) : Block

@Composable
internal fun ReferencePart(part: Part, view: ScreenPresenter, modifier: Modifier = Modifier) {
    val s = part.style
    val control = part.control
    if (control is Entry) {
        val snapshot by view.form.state.collectAsStateWithLifecycle()
        if (!view.matches(control, snapshot.values)) return
    }
    val group = part.options
    val selected = group != null && view.selection(group) == part.pick
    val choiceBackground = if (selected) {
        if (s.weight > 0f) Color.White else Navy
    } else if (s.weight > 0f) Color.Transparent else Color.White
    val background = if (group != null) choiceBackground else Color(s.background)
    val ink = when {
        group != null -> if (selected && s.weight == 0f) Color.White else Navy
        s.ink != 0L -> Color(s.ink)
        else -> LocalContentColor.current
    }
    val shape = RoundedCornerShape(s.radius.dp)
    var box = modifier
    if (s.topMargin > 0) box = box.padding(top = s.topMargin.dp)
    if (s.maxWidth > 0) box = box.widthIn(max = s.maxWidth.dp)
    box = when {
        s.width > 0 -> box.width(s.width.dp)
        s.fill -> box.fillMaxWidth()
        else -> box
    }
    // Fixed bars and decorative shapes retain their proportions. Text-bearing controls can grow with font scale.
    if (s.height > 0) box = if (part.kind == Kind.Space || part.kind == Kind.Icon) box.height(s.height.dp)
        else box.heightIn(min = s.height.dp)
    if (s.minHeight > 0) box = box.heightIn(min = s.minHeight.dp)
    if (s.radius > 0) box = box.clip(shape)
    if (background.alpha > 0f) box = box.background(background, shape)
    if (control is Entry && control.target == null && view.selected(control)) box = box.border(2.dp, Blue, shape)
    else if (s.border != 0L) box = box.border(s.stroke.dp, Color(s.border), shape)
    if (part.kind != Kind.Control && (control != null || group != null)) {
        box = box.clickable(enabled = (control as? Action)?.disabled != true, role = Role.Button) {
            when {
                group != null -> view.choose(group, part.pick)
                control is Entry -> view.select(control)
                control is Action -> view.act(control)
                else -> Unit
            }
        }
        if (part.description.isNotEmpty()) box = box.semantics { contentDescription = part.description }
    }
    s.padding?.let { box = box.padding(it.left.dp, it.top.dp, it.right.dp, it.bottom.dp) }
    val parent = LocalTextStyle.current
    val type = parent.copy(
        fontSize = if (s.fontSize > 0) s.fontSize.sp else parent.fontSize,
        lineHeight = when {
            s.lineHeight > 0 -> s.lineHeight.sp
            s.fontSize > 0 -> (s.fontSize * 1.32f).sp
            else -> parent.lineHeight
        },
        fontWeight = if (s.boldness > 0) FontWeight(s.boldness) else parent.fontWeight,
        letterSpacing = 0.sp,
    )
    CompositionLocalProvider(LocalContentColor provides ink, LocalTextStyle provides type) {
        when (part.kind) {
            Kind.Icon -> if (part.brand) Image(painterResource(part.image), "Qist",
                box.background(Brush.linearGradient(listOf(BrandGradientStart, Blue)), CircleShape))
                else Icon(painterResource(part.image), null, box, tint = ink)
            Kind.Space -> Spacer(box)
            Kind.Text -> {
                val alignment = when {
                    s.textAlign == Align.Center || s.main == Align.Center -> TextAlign.Center
                    s.textAlign == Align.End -> TextAlign.End
                    else -> TextAlign.Start
                }
                Box(box.then(if (part.heading) Modifier.semantics { heading() } else Modifier),
                    contentAlignment = if (alignment == TextAlign.Center) Alignment.Center else Alignment.CenterStart) {
                    Text(view.display(part.text), color = ink, textAlign = alignment)
                }
            }
            Kind.Control -> Box(box) { control?.let { Blocks(listOf(it), view) } }
            Kind.Row -> {
                val align = when (s.cross) {
                    Align.Center -> Alignment.CenterVertically
                    Align.End -> Alignment.Bottom
                    else -> Alignment.Top
                }
                val arrangement = when (s.main) {
                    Align.Between -> Arrangement.SpaceBetween
                    Align.Center -> Arrangement.spacedBy(s.gap.dp, Alignment.CenterHorizontally)
                    Align.End -> Arrangement.spacedBy(s.gap.dp, Alignment.End)
                    else -> Arrangement.spacedBy(s.gap.dp)
                }
                val chips = part.children.size > 1 && part.children.all { it.options != null && it.style.weight == 0f }
                Row(if (chips) box.horizontalScroll(rememberScrollState()) else box,
                    verticalAlignment = align, horizontalArrangement = arrangement) {
                    part.children.forEach { child ->
                        val flex = child.style.weight
                        val cell = when {
                            flex > 0 -> Modifier.weight(flex)
                            (child.kind == Kind.Column || (child.kind == Kind.Control && child.control is Action)) &&
                                child.style.width == 0f && !child.style.fill ->
                                Modifier.width(IntrinsicSize.Max)
                            else -> Modifier
                        }
                        ReferencePart(child, view, cell)
                    }
                }
            }
            Kind.Column -> {
                val align = when (s.cross) {
                    Align.Center -> Alignment.CenterHorizontally
                    Align.End -> Alignment.End
                    else -> Alignment.Start
                }
                val vertical = when (s.main) {
                    Align.Center -> Alignment.CenterVertically
                    Align.End -> Alignment.Bottom
                    else -> Alignment.Top
                }
                Column(box, verticalArrangement = Arrangement.spacedBy(s.gap.dp, vertical), horizontalAlignment = align) {
                    part.children.forEach { child ->
                        val stretch = s.cross == Align.Start && child.style.width == 0f
                        val childModifier = when {
                            child.style.centerSelf -> Modifier.align(Alignment.CenterHorizontally)
                            stretch -> Modifier.fillMaxWidth()
                            else -> Modifier
                        }
                        ReferencePart(child, view, childModifier)
                    }
                }
            }
        }
    }
}

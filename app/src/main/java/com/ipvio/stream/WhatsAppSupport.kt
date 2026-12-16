package com.ipvio.stream

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Official VORTEX TV WhatsApp technical support details and launcher helper.
 */
object SupportContact {
    const val PHONE_DISPLAY = "+966 59 703 0263"
    const val WA_URL = "https://wa.me/966597030263"
    private const val PKG_WHATSAPP = "com.whatsapp"
    private const val PKG_WHATSAPP_BUSINESS = "com.whatsapp.w4b"

    internal fun buildIntent(targetPackage: String? = null): Intent =
        Intent(Intent.ACTION_VIEW, Uri.parse(WA_URL)).apply {
            if (targetPackage != null) setPackage(targetPackage)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

    /**
     * Opens the official WhatsApp support chat directly when WhatsApp or WhatsApp Business is installed,
     * falling back to the system browser (https://wa.me/966597030263) otherwise.
     */
    fun openWhatsApp(ctx: Context) {
        val packages = listOf(PKG_WHATSAPP, PKG_WHATSAPP_BUSINESS)
        for (pkg in packages) {
            try {
                ctx.startActivity(buildIntent(pkg))
                return
            } catch (_: ActivityNotFoundException) {
                // Try the next installed WhatsApp variant or browser fallback
            } catch (_: SecurityException) {
                // Continue to generic URL launch
            }
        }
        try {
            ctx.startActivity(buildIntent(null))
        } catch (_: Throwable) {
            AppToast.show(ctx, "${Lang.tr("WhatsApp Support")}: $PHONE_DISPLAY", true)
        }
    }
}

/**
 * Authentic WhatsApp vector emblem drawn cleanly on a 24x24 Canvas grid:
 * green speech-bubble with bottom-left tail, crisp white border, and white telephone receiver.
 */
@Composable
fun WhatsAppIcon(modifier: Modifier = Modifier, size: Dp = 18.dp) {
    Canvas(modifier.size(size)) {
        val u = this.size.minDimension / 24f

        // Outer speech-bubble silhouette with pointed bottom-left tail
        val bubble = Path().apply {
            moveTo(12.2f * u, 2.4f * u)
            cubicTo(17.5f * u, 2.4f * u, 21.8f * u, 6.6f * u, 21.8f * u, 11.8f * u)
            cubicTo(21.8f * u, 17.0f * u, 17.5f * u, 21.2f * u, 12.2f * u, 21.2f * u)
            cubicTo(10.5f * u, 21.2f * u, 8.9f * u, 20.8f * u, 7.5f * u, 20.0f * u)
            lineTo(2.7f * u, 21.3f * u)
            lineTo(4.0f * u, 16.6f * u)
            cubicTo(3.1f * u, 15.2f * u, 2.6f * u, 13.5f * u, 2.6f * u, 11.8f * u)
            cubicTo(2.6f * u, 6.6f * u, 6.9f * u, 2.4f * u, 12.2f * u, 2.4f * u)
            close()
        }
        drawPath(bubble, DS.BrandWhatsapp)
        drawPath(bubble, Color.White, style = Stroke(width = 1.4f * u, join = StrokeJoin.Round, cap = StrokeCap.Round))

        // White curved telephone handset inside the bubble
        val phone = Path().apply {
            moveTo(9.0f * u, 7.2f * u)
            cubicTo(8.7f * u, 7.2f * u, 8.2f * u, 7.4f * u, 7.8f * u, 7.8f * u)
            cubicTo(7.2f * u, 8.4f * u, 7.0f * u, 9.4f * u, 7.3f * u, 10.6f * u)
            cubicTo(8.0f * u, 12.8f * u, 10.1f * u, 15.0f * u, 12.6f * u, 16.1f * u)
            cubicTo(14.0f * u, 16.7f * u, 15.3f * u, 16.6f * u, 16.1f * u, 15.8f * u)
            cubicTo(16.6f * u, 15.3f * u, 16.8f * u, 14.5f * u, 16.7f * u, 14.1f * u)
            cubicTo(16.6f * u, 13.9f * u, 16.4f * u, 13.8f * u, 16.0f * u, 13.6f * u)
            lineTo(14.5f * u, 12.9f * u)
            cubicTo(14.2f * u, 12.7f * u, 13.9f * u, 12.8f * u, 13.7f * u, 13.1f * u)
            lineTo(13.2f * u, 13.7f * u)
            cubicTo(13.0f * u, 13.9f * u, 12.7f * u, 14.0f * u, 12.4f * u, 13.8f * u)
            cubicTo(11.3f * u, 13.3f * u, 10.3f * u, 12.3f * u, 9.8f * u, 11.2f * u)
            cubicTo(9.7f * u, 10.9f * u, 9.8f * u, 10.6f * u, 10.0f * u, 10.4f * u)
            lineTo(10.5f * u, 9.8f * u)
            cubicTo(10.7f * u, 9.6f * u, 10.7f * u, 9.3f * u, 10.6f * u, 9.0f * u)
            lineTo(9.9f * u, 7.6f * u)
            cubicTo(9.7f * u, 7.3f * u, 9.3f * u, 7.2f * u, 9.0f * u, 7.2f * u)
            close()
        }
        drawPath(phone, Color.White)
    }
}

/**
 * VORTEX TV WhatsApp support pill button.
 * Visual geometry and two-line composition follow the SONIX reference button (caption above,
 * authentic WhatsApp icon + LTR phone number below) while keeping strict VORTEX TV Gold/Orange
 * and deep dark #080A12 styling, full touch target sizing, and crisp Android TV D-pad focus support.
 */
@Composable
fun WhatsAppSupportButton(
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    trackHomeFocus: Boolean = false
) {
    val ctx = LocalContext.current
    val tv = currentSizeClass() == SizeClass.TV
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (focused) focusScale(1.05f) else 1f, focusTween(), label = "waBtn")
    val shape = RoundedCornerShape(DS.RadiusPillPercent)

    val labelText = Lang.tr("Support & Aktivierung")
    val a11yDesc = "$labelText ${SupportContact.PHONE_DISPLAY}"

    val restingBg = Brush.horizontalGradient(
        listOf(DS.BrandBg.copy(alpha = 0.94f), Color(0xFF141929).copy(alpha = 0.94f))
    )
    val focusedBg = Brush.horizontalGradient(
        listOf(DS.BrandGold, DS.BrandOrange)
    )
    val restingBorder = Brush.horizontalGradient(
        listOf(DS.BrandGold.copy(alpha = 0.88f), DS.BrandOrange.copy(alpha = 0.88f))
    )
    val focusedBorder = Brush.horizontalGradient(
        listOf(DS.FocusFill, DS.FocusFill)
    )

    val topInk = if (focused) DS.FocusInk.copy(alpha = 0.85f) else Tok.TextMid
    val numInk = if (focused) DS.FocusInk else Color.White

    val baseMod = modifier
        .testTag("whatsapp_support_button")
        .semantics(mergeDescendants = true) { contentDescription = a11yDesc }
        .graphicsLayer { scaleX = scale; scaleY = scale }
        .let { m -> if (tv) m.heightIn(min = dpx(if (compact) 48 else 52)) else m.heightIn(min = DS.TouchMin).defaultMinSize(minHeight = 48.dp) }
        .clip(shape)
        .background(if (focused) focusedBg else restingBg)
        .border(if (focused) 2.dp else 1.2.dp, if (focused) focusedBorder else restingBorder, shape)
        .onFocusChanged { focused = it.isFocused }
        .let { m -> if (trackHomeFocus) m.trackFocus() else m }
        .clickable(role = Role.Button, onClickLabel = labelText) {
            SupportContact.openWhatsApp(ctx)
        }
        .padding(
            horizontal = if (tv) dpx(if (compact) 14 else 18) else if (compact) 12.dp else 16.dp,
            vertical = if (tv) dpx(5) else 6.dp
        )

    Column(
        modifier = baseMod,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = labelText,
            color = topInk,
            fontSize = if (tv) spx(if (compact) 11 else 12) else if (compact) 11.sp else 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            raw = true
        )
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(if (tv) dpx(7) else 6.dp)
            ) {
                WhatsAppIcon(size = if (tv) dpx(if (compact) 15 else 17) else if (compact) 15.dp else 17.dp)
                Text(
                    text = SupportContact.PHONE_DISPLAY,
                    color = numInk,
                    fontSize = if (tv) spx(if (compact) 13 else 14) else if (compact) 13.sp else 14.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    raw = true
                )
            }
        }
    }
}

package com.example.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Crisp 2D raised container with a solid darker bottom shadow lip,
 * vertical light-to-shade gradient face, and a subtle top highlight sheen.
 * Uses zero Offscreen compositing or BlendMode.SrcIn so it renders cleanly everywhere.
 */
@Composable
fun Tactile2DSurface(
    shape: Shape,
    faceBrush: Brush,
    lipColor: Color,
    borderColor: Color,
    modifier: Modifier = Modifier,
    borderWidth: Dp = 1.dp,
    lipDepth: Dp = 2.5.dp,
    highlightAlpha: Float = 0.48f,
    isPressed: Boolean = false,
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable BoxScope.() -> Unit
) {
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) lipDepth else 0.dp,
        animationSpec = tween(durationMillis = 80),
        label = "tactile_press_offset"
    )
    val sheenBrush = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = highlightAlpha),
            Color.White.copy(alpha = highlightAlpha * 0.25f),
            Color.Transparent
        )
    )

    Box(
        modifier = modifier.padding(bottom = lipDepth)
    ) {
        // Raised 2D bottom shadow lip
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(y = lipDepth)
                .clip(shape)
                .background(lipColor)
        )

        // Foreground lit face
        Box(
            modifier = Modifier
                .offset(y = pressOffset)
                .clip(shape)
                .background(faceBrush)
                .border(borderWidth, borderColor, shape),
            contentAlignment = contentAlignment
        ) {
            // Subtle top specular highlight band for 2D light reflection
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .align(Alignment.TopCenter)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.48f)
                        .background(sheenBrush)
                )
            }
            content()
        }
    }
}

/**
 * Lively 2D icon symbol rendered with a soft directional shadow/highlight duplicate
 * behind the main glyph for crisp tactile depth without offscreen blend modes.
 */
@Composable
fun LivelyIconSymbol(
    imageVector: ImageVector,
    contentDescription: String?,
    tint: Color,
    size: Dp,
    modifier: Modifier = Modifier,
    shadowColor: Color = Color.White.copy(alpha = 0.85f),
    shadowOffsetY: Dp = 1.dp
) {
    Box(
        modifier = modifier.size(size + 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            tint = shadowColor,
            modifier = Modifier
                .size(size)
                .offset(y = shadowOffsetY)
        )
        Icon(
            imageVector = imageVector,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(size)
        )
    }
}

/**
 * Raised 2D square/circle button face helper with vibrant gradient & crisp shadow lip.
 */
@Composable
fun Tactile2DIconBadge(
    size: Dp,
    shape: Shape = RoundedCornerShape(12.dp),
    topColor: Color,
    bottomColor: Color,
    lipColor: Color,
    borderColor: Color,
    icon: ImageVector,
    iconTint: Color,
    iconShadowColor: Color,
    contentDescription: String?,
    iconSize: Dp = size * 0.52f,
    lipDepth: Dp = 2.5.dp,
    highlightAlpha: Float = 0.36f,
    isPressed: Boolean = false
) {
    val faceBrush = Brush.verticalGradient(colors = listOf(topColor, bottomColor))
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) lipDepth else 0.dp,
        animationSpec = tween(durationMillis = 80),
        label = "tactile_badge_offset"
    )
    val sheenBrush = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = highlightAlpha),
            Color.Transparent
        )
    )

    Box(
        modifier = Modifier
            .size(width = size, height = size + lipDepth),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .offset(y = lipDepth)
                .clip(shape)
                .background(lipColor)
        )
        Box(
            modifier = Modifier
                .size(size)
                .offset(y = pressOffset)
                .clip(shape)
                .background(faceBrush)
                .border(1.dp, borderColor, shape),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.46f)
                    .align(Alignment.TopCenter)
                    .background(sheenBrush)
            )
            LivelyIconSymbol(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconTint,
                size = iconSize,
                shadowColor = iconShadowColor,
                shadowOffsetY = 1.dp
            )
        }
    }
}

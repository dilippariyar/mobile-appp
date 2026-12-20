package com.wayfinder.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import com.wayfinder.app.data.SceneStyle
import kotlin.math.sin

@Composable
fun ScenicArtwork(
    scene: SceneStyle,
    description: String,
    modifier: Modifier = Modifier,
    animationPhase: Float = 0f
) {
    Canvas(
        modifier = modifier.semantics {
            role = Role.Image
            contentDescription = description
        }
    ) {
        val w = size.width
        val h = size.height
        val drift = sin(animationPhase.toDouble()).toFloat() * w * 0.04f

        when (scene) {
            SceneStyle.AlpineLake -> {
                drawRect(
                    Brush.verticalGradient(
                        listOf(Color(0xFF2B6F8E), Color(0xFF8CC5CF), Color(0xFFEBD9B4))
                    )
                )
                drawCircle(
                    color = Color(0xFFFFE09E),
                    radius = h * 0.14f,
                    center = Offset(w * 0.76f + drift * 0.4f, h * 0.28f)
                )
                val farPeak = Path().apply {
                    moveTo(0f, h * 0.65f)
                    lineTo(w * 0.25f, h * 0.34f)
                    lineTo(w * 0.48f, h * 0.56f)
                    lineTo(w * 0.72f, h * 0.28f)
                    lineTo(w, h * 0.58f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(farPeak, Color(0xFF2F5E59))
                val nearPeak = Path().apply {
                    moveTo(0f, h * 0.72f)
                    lineTo(w * 0.2f, h * 0.48f)
                    lineTo(w * 0.52f, h * 0.66f)
                    lineTo(w * 0.85f, h * 0.46f)
                    lineTo(w, h * 0.62f)
                    lineTo(w, h * 0.72f)
                    close()
                }
                drawPath(nearPeak, Color(0xFF1A4338))
                // Water reflection
                drawRect(
                    Brush.verticalGradient(listOf(Color(0xFF2D8A8A), Color(0xFF144B52))),
                    topLeft = Offset(0f, h * 0.68f),
                    size = Size(w, h * 0.32f)
                )
                drawLine(
                    color = Color(0x88FFE6A7),
                    start = Offset(w * 0.64f + drift, h * 0.78f),
                    end = Offset(w * 0.88f + drift, h * 0.78f),
                    strokeWidth = h * 0.025f
                )
                drawLine(
                    color = Color(0x55FFFFFF),
                    start = Offset(w * 0.14f - drift, h * 0.84f),
                    end = Offset(w * 0.44f - drift, h * 0.84f),
                    strokeWidth = h * 0.018f
                )
            }

            SceneStyle.CedarRidge -> {
                drawRect(
                    Brush.verticalGradient(
                        listOf(Color(0xFF3E7A65), Color(0xFF83B89E), Color(0xFFDCECD9))
                    )
                )
                drawCircle(
                    color = Color(0xFFF6E7B4),
                    radius = h * 0.16f,
                    center = Offset(w * 0.22f + drift * 0.3f, h * 0.24f)
                )
                val ridge1 = Path().apply {
                    moveTo(0f, h * 0.55f)
                    quadraticTo(w * 0.4f, h * 0.34f, w, h * 0.58f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(ridge1, Color(0xFF2B6049))
                val ridge2 = Path().apply {
                    moveTo(0f, h * 0.68f)
                    quadraticTo(w * 0.62f, h * 0.48f, w, h * 0.72f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(ridge2, Color(0xFF1A4331))
                // Winding footpath
                val trail = Path().apply {
                    moveTo(w * 0.42f, h)
                    quadraticTo(w * 0.58f, h * 0.80f, w * 0.35f, h * 0.65f)
                }
                drawPath(trail, Color(0xFFD8B78C), style = androidx.compose.ui.graphics.drawscope.Stroke(width = h * 0.045f))
            }

            SceneStyle.GoldenCanyon -> {
                drawRect(
                    Brush.verticalGradient(
                        listOf(Color(0xFF3E6C9E), Color(0xFFD78C56), Color(0xFFF4C585))
                    )
                )
                drawCircle(
                    color = Color(0xFFFFF0C2),
                    radius = h * 0.12f,
                    center = Offset(w * 0.52f + drift * 0.2f, h * 0.38f)
                )
                val leftWall = Path().apply {
                    moveTo(0f, h * 0.30f)
                    lineTo(w * 0.30f, h * 0.34f)
                    lineTo(w * 0.42f, h * 0.76f)
                    lineTo(0f, h)
                    close()
                }
                drawPath(leftWall, Color(0xFFA64B2A))
                val rightWall = Path().apply {
                    moveTo(w, h * 0.26f)
                    lineTo(w * 0.68f, h * 0.32f)
                    lineTo(w * 0.56f, h * 0.78f)
                    lineTo(w, h)
                    close()
                }
                drawPath(rightWall, Color(0xFF8E3B1E))
                val floor = Path().apply {
                    moveTo(0f, h * 0.82f)
                    lineTo(w * 0.45f, h * 0.72f)
                    lineTo(w * 0.58f, h * 0.72f)
                    lineTo(w, h * 0.82f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(floor, Color(0xFFD57B42))
            }

            SceneStyle.CoastalCliffs -> {
                drawRect(
                    Brush.verticalGradient(
                        listOf(Color(0xFF3A7CA5), Color(0xFF87C0CD), Color(0xFFECF4F6))
                    )
                )
                drawRect(
                    color = Color(0xFF1E6091),
                    topLeft = Offset(0f, h * 0.55f),
                    size = Size(w, h * 0.45f)
                )
                val cliff = Path().apply {
                    moveTo(0f, h * 0.38f)
                    lineTo(w * 0.42f, h * 0.48f)
                    lineTo(w * 0.56f, h * 0.84f)
                    lineTo(0f, h)
                    close()
                }
                drawPath(cliff, Color(0xFF2D6A4F))
                drawLine(
                    color = Color(0xCCFFFFFF),
                    start = Offset(w * 0.52f + drift, h * 0.68f),
                    end = Offset(w * 0.92f + drift, h * 0.68f),
                    strokeWidth = h * 0.03f
                )
                drawLine(
                    color = Color(0x99FFFFFF),
                    start = Offset(w * 0.60f - drift, h * 0.80f),
                    end = Offset(w * 0.96f - drift, h * 0.80f),
                    strokeWidth = h * 0.022f
                )
            }

            SceneStyle.LanternCamp -> {
                drawRect(
                    Brush.verticalGradient(
                        listOf(Color(0xFF132238), Color(0xFF264263), Color(0xFF475D7A))
                    )
                )
                val starPositions = listOf(
                    Offset(0.14f, 0.16f), Offset(0.32f, 0.24f), Offset(0.55f, 0.12f),
                    Offset(0.76f, 0.20f), Offset(0.88f, 0.30f), Offset(0.22f, 0.36f)
                )
                starPositions.forEach { pt ->
                    drawCircle(
                        color = Color(0xFFFFF8D6),
                        radius = h * 0.015f,
                        center = Offset(pt.x * w, pt.y * h)
                    )
                }
                val hill = Path().apply {
                    moveTo(0f, h * 0.66f)
                    quadraticTo(w * 0.5f, h * 0.52f, w, h * 0.68f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(hill, Color(0xFF172B24))
                // Glowing lantern tent
                drawCircle(
                    color = Color(0x66FFB74D),
                    radius = h * 0.20f,
                    center = Offset(w * 0.52f, h * 0.68f)
                )
                val tent = Path().apply {
                    moveTo(w * 0.36f, h * 0.78f)
                    lineTo(w * 0.52f, h * 0.56f)
                    lineTo(w * 0.68f, h * 0.78f)
                    close()
                }
                drawPath(tent, Color(0xFFF39C12))
            }

            SceneStyle.MistyPines -> {
                drawRect(
                    Brush.verticalGradient(
                        listOf(Color(0xFF5C7582), Color(0xFFB5C7CE), Color(0xFFE7EFF0))
                    )
                )
                val m1 = Path().apply {
                    moveTo(0f, h * 0.58f)
                    lineTo(w * 0.28f, h * 0.30f)
                    lineTo(w * 0.58f, h * 0.54f)
                    lineTo(w * 0.84f, h * 0.24f)
                    lineTo(w, h * 0.44f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(m1, Color(0xFF3E5B5C))
                drawRect(
                    Brush.verticalGradient(listOf(Color(0x88EDF4F5), Color(0x22EDF4F5))),
                    topLeft = Offset(0f, h * 0.46f),
                    size = Size(w, h * 0.22f)
                )
                val m2 = Path().apply {
                    moveTo(0f, h * 0.74f)
                    lineTo(w * 0.32f, h * 0.54f)
                    lineTo(w * 0.66f, h * 0.70f)
                    lineTo(w, h * 0.56f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(m2, Color(0xFF1F3B3A))
            }
        }
    }
}

@Composable
fun ProfileAvatar(
    description: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(Color(0xFF145A45))
            .semantics {
                role = Role.Image
                contentDescription = description
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                color = Color(0xFFCCEADF),
                radius = w * 0.19f,
                center = Offset(w * 0.5f, h * 0.37f)
            )
            drawCircle(
                color = Color(0xFFCCEADF),
                radius = w * 0.36f,
                center = Offset(w * 0.5f, h * 0.88f)
            )
        }
    }
}

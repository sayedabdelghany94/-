package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.data.model.StoreInfo
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun StoreLogoBadge(
    store: StoreInfo?,
    size: Dp = 40.dp,
    modifier: Modifier = Modifier
) {
    val cornerRadius = (size * 0.28f).coerceAtLeast(6.dp)
    val shape = RoundedCornerShape(cornerRadius)
    val logoUrl = store?.logoUrl
    val isPreview = LocalInspectionMode.current

    if (store == null || logoUrl.isNullOrBlank() || isPreview) {
        StoreVectorLogoMark(store = store, size = size, modifier = modifier)
        return
    }

    var isLowResFallback by remember(logoUrl) { mutableStateOf(false) }

    if (isLowResFallback) {
        StoreVectorLogoMark(store = store, size = size, modifier = modifier)
        return
    }

    val context = LocalContext.current
    val request = remember(logoUrl, context) {
        ImageRequest.Builder(context)
            .data(logoUrl)
            .crossfade(true)
            .build()
    }

    Surface(
        modifier = modifier.size(size),
        shape = shape,
        color = Color.White,
        border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)),
        shadowElevation = 0.5.dp
    ) {
        SubcomposeAsyncImage(
            model = request,
            contentDescription = "شعار ${store.nameAr}",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding((size * 0.14f).coerceAtLeast(2.dp)),
            onSuccess = { state ->
                val drawable = state.result.drawable
                // Google Favicon service returns a generic 16x16 globe when no brand icon is found.
                if (drawable.intrinsicWidth in 1..20 && drawable.intrinsicHeight in 1..20) {
                    isLowResFallback = true
                }
            },
            loading = {
                StoreVectorLogoMark(store = store, size = size)
            },
            error = {
                StoreVectorLogoMark(store = store, size = size)
            }
        )
    }
}

@Composable
fun StoreVectorLogoMark(
    store: StoreInfo?,
    size: Dp = 40.dp,
    modifier: Modifier = Modifier
) {
    val cornerRadius = (size * 0.28f).coerceAtLeast(6.dp)
    val shape = RoundedCornerShape(cornerRadius)
    val scaleFactor = size.value / 44f
    val storeId = store?.id

    when (storeId) {
        "amazon_eg" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF232F3E)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val smilePath = Path().apply {
                        moveTo(w * 0.20f, h * 0.68f)
                        quadraticTo(w * 0.50f, h * 0.86f, w * 0.78f, h * 0.66f)
                    }
                    drawPath(
                        path = smilePath,
                        color = Color(0xFFFF9900),
                        style = Stroke(width = w * 0.085f, cap = StrokeCap.Round)
                    )
                    // Smile arrow head
                    val arrowPath = Path().apply {
                        moveTo(w * 0.69f, h * 0.62f)
                        lineTo(w * 0.81f, h * 0.64f)
                        lineTo(w * 0.76f, h * 0.76f)
                    }
                    drawPath(
                        path = arrowPath,
                        color = Color(0xFFFF9900),
                        style = Stroke(width = w * 0.06f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }
                Text(
                    text = "a",
                    color = Color.White,
                    fontSize = (22f * scaleFactor).sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(bottom = (5f * scaleFactor).dp),
                    maxLines = 1
                )
            }
        }

        "noon_eg" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFFFEEE00)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    // Noon bowl curve (ن)
                    val bowl = Path().apply {
                        moveTo(w * 0.23f, h * 0.44f)
                        quadraticTo(w * 0.23f, h * 0.74f, w * 0.50f, h * 0.74f)
                        quadraticTo(w * 0.77f, h * 0.74f, w * 0.77f, h * 0.44f)
                    }
                    drawPath(
                        path = bowl,
                        color = Color(0xFF1A1A1A),
                        style = Stroke(width = w * 0.11f, cap = StrokeCap.Round)
                    )
                    drawCircle(
                        color = Color(0xFF1A1A1A),
                        radius = w * 0.075f,
                        center = Offset(w * 0.50f, h * 0.34f)
                    )
                }
            }
        }

        "dubaiphone" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF4A148C)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    drawRoundRect(
                        color = Color(0xFFCE93D8).copy(alpha = 0.28f),
                        topLeft = Offset(w * 0.14f, h * 0.14f),
                        size = Size(w * 0.72f, h * 0.72f),
                        cornerRadius = CornerRadius(w * 0.18f, w * 0.18f),
                        style = Stroke(width = w * 0.055f)
                    )
                }
                Text(
                    text = "DP",
                    color = Color.White,
                    fontSize = (15f * scaleFactor).sp,
                    fontWeight = FontWeight.Black,
                    maxLines = 1
                )
            }
        }

        "btech" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF00529B)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "B.T",
                        color = Color.White,
                        fontSize = (14f * scaleFactor).sp,
                        fontWeight = FontWeight.Black,
                        lineHeight = (15f * scaleFactor).sp,
                        maxLines = 1
                    )
                }
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawCircle(
                        color = Color(0xFFF58220),
                        radius = this.size.width * 0.095f,
                        center = Offset(this.size.width * 0.78f, this.size.height * 0.24f)
                    )
                }
            }
        }

        "raneen" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFFD81B60)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    // Minimal bell arc accent
                    val arc = Path().apply {
                        moveTo(w * 0.28f, h * 0.26f)
                        quadraticTo(w * 0.50f, h * 0.12f, w * 0.72f, h * 0.26f)
                    }
                    drawPath(
                        path = arc,
                        color = Color(0xFFFDE047),
                        style = Stroke(width = w * 0.06f, cap = StrokeCap.Round)
                    )
                }
                Text(
                    text = "رنين",
                    color = Color.White,
                    fontSize = (11.5f * scaleFactor).sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
        }

        "sharaf_dg" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF0D47A1)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val corner = Path().apply {
                        moveTo(w * 0.62f, 0f)
                        lineTo(w, 0f)
                        lineTo(w, h * 0.38f)
                        close()
                    }
                    drawPath(corner, color = Color(0xFFFFD600))
                }
                Text(
                    text = "DG",
                    color = Color.White,
                    fontSize = (15f * scaleFactor).sp,
                    fontWeight = FontWeight.Black,
                    maxLines = 1
                )
            }
        }

        "elaraby" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF00695C)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val cx = w / 2f
                    val cy = h / 2f
                    val r = w * 0.40f
                    val hex = Path().apply {
                        for (i in 0 until 6) {
                            val angle = Math.toRadians((i * 60 - 30).toDouble())
                            val x = cx + r * cos(angle).toFloat()
                            val y = cy + r * sin(angle).toFloat()
                            if (i == 0) moveTo(x, y) else lineTo(x, y)
                        }
                        close()
                    }
                    drawPath(
                        path = hex,
                        color = Color(0xFF80CBC4).copy(alpha = 0.4f),
                        style = Stroke(width = w * 0.055f)
                    )
                }
                Text(
                    text = "العربي",
                    color = Color.White,
                    fontSize = (9.5f * scaleFactor).sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
        }

        "fresh_eg" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFFD61F26)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    // Crisp stylized wave accent under wordmark
                    val wave = Path().apply {
                        moveTo(w * 0.16f, h * 0.72f)
                        quadraticTo(w * 0.50f, h * 0.86f, w * 0.84f, h * 0.72f)
                    }
                    drawPath(
                        path = wave,
                        color = Color.White.copy(alpha = 0.85f),
                        style = Stroke(width = w * 0.055f, cap = StrokeCap.Round)
                    )
                }
                Text(
                    text = "فريش",
                    color = Color.White,
                    fontSize = (11f * scaleFactor).sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(bottom = (3f * scaleFactor).dp),
                    maxLines = 1
                )
            }
        }

        "lg_eg" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFFA50034)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val cx = w / 2f
                    val cy = h / 2f
                    val r = w * 0.34f
                    // Minimal LG emblem ring with top-right gap
                    drawArc(
                        color = Color.White,
                        startAngle = -75f,
                        sweepAngle = 315f,
                        useCenter = false,
                        topLeft = Offset(cx - r, cy - r),
                        size = Size(r * 2f, r * 2f),
                        style = Stroke(width = w * 0.065f, cap = StrokeCap.Round)
                    )
                    // Vertical stroke ("L")
                    drawLine(
                        color = Color.White,
                        start = Offset(cx, cy - r * 0.48f),
                        end = Offset(cx, cy + r * 0.38f),
                        strokeWidth = w * 0.062f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = Color.White,
                        start = Offset(cx, cy + r * 0.38f),
                        end = Offset(cx + r * 0.24f, cy + r * 0.38f),
                        strokeWidth = w * 0.062f,
                        cap = StrokeCap.Round
                    )
                    // Eye dot
                    drawCircle(
                        color = Color.White,
                        radius = w * 0.052f,
                        center = Offset(cx - r * 0.36f, cy - r * 0.22f)
                    )
                }
            }
        }

        "ustores_eg" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF0072CE)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    drawCircle(
                        color = Color(0xFF7DD3FC).copy(alpha = 0.45f),
                        radius = w * 0.38f,
                        style = Stroke(width = w * 0.055f)
                    )
                }
                Text(
                    text = "U",
                    color = Color.White,
                    fontSize = (20f * scaleFactor).sp,
                    fontWeight = FontWeight.Black,
                    maxLines = 1
                )
            }
        }

        "twob" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFFE65100)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "2B",
                    color = Color.White,
                    fontSize = (17f * scaleFactor).sp,
                    fontWeight = FontWeight.Black,
                    maxLines = 1
                )
            }
        }

        "dream2000" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFFC62828)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "D2K",
                    color = Color.White,
                    fontSize = (12.5f * scaleFactor).sp,
                    fontWeight = FontWeight.Black,
                    maxLines = 1
                )
            }
        }

        "raya" -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(Color(0xFF00796B)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val wave = Path().apply {
                        moveTo(w * 0.18f, h * 0.72f)
                        quadraticTo(w * 0.36f, h * 0.60f, w * 0.50f, h * 0.72f)
                        quadraticTo(w * 0.66f, h * 0.84f, w * 0.82f, h * 0.68f)
                    }
                    drawPath(
                        path = wave,
                        color = Color(0xFFA7F3D0),
                        style = Stroke(width = w * 0.06f, cap = StrokeCap.Round)
                    )
                }
                Text(
                    text = "Raya",
                    color = Color.White,
                    fontSize = (10.5f * scaleFactor).sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(bottom = (4f * scaleFactor).dp),
                    maxLines = 1
                )
            }
        }

        "jumia_eg" -> {
            Surface(
                modifier = modifier.size(size),
                shape = shape,
                color = Color.White,
                border = BorderStroke(0.8.dp, Color(0xFFF68B1E).copy(alpha = 0.45f))
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val cx = w / 2f
                    val cy = h / 2f
                    drawCircle(color = Color(0xFFF68B1E), radius = w * 0.36f, center = Offset(cx, cy))
                    val outerR = w * 0.20f
                    val innerR = w * 0.085f
                    val star = Path().apply {
                        for (i in 0 until 10) {
                            val r = if (i % 2 == 0) outerR else innerR
                            val angle = Math.toRadians((i * 36 - 90).toDouble())
                            val x = cx + r * cos(angle).toFloat()
                            val y = cy + r * sin(angle).toFloat()
                            if (i == 0) moveTo(x, y) else lineTo(x, y)
                        }
                        close()
                    }
                    drawPath(star, color = Color.White)
                }
            }
        }

        else -> {
            Box(
                modifier = modifier
                    .size(size)
                    .clip(shape)
                    .background(store?.brandColor ?: MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = store?.shortCode ?: "EG",
                    color = Color.White,
                    fontSize = (12f * scaleFactor).sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
        }
    }
}

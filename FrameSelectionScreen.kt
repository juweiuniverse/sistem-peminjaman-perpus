package com.example.snaphoriafiks.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snaphoriafiks.ui.theme.SnaphoriaFiksTheme

@Composable
fun FrameSelectionScreen(
    viewModel: SnaphoriaViewModel? = null,
    onBackClick: () -> Unit,
    onContinueClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeFrames = remember(viewModel?.activeEventCode, viewModel?.frames) {
        viewModel?.activeAssignedFrames
            ?: PhotoboothEventRepository.frames.filter { it.isActive }
    }

    var selectedFrameId by remember(activeFrames) {
        mutableStateOf(activeFrames.firstOrNull()?.id ?: "classic")
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Top Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(40.dp)
                        .shadow(1.5.dp, CircleShape)
                        .background(Color.White, CircleShape)
                        .border(0.9.dp, Color(0xFFE8E3DD), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = DarkTextColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Text(
                    text = "Select Frame",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Medium,
                        fontSize = 20.sp,
                        color = DarkTextColor
                    ),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Subtitle
            Text(
                text = "Choose a layout for your photobooth session.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    color = PrimaryColor
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Grid of Active Frames
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                activeFrames.chunked(2).forEach { rowFrames ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        rowFrames.forEach { frame ->
                            FrameCard(
                                frame = frame,
                                isSelected = selectedFrameId == frame.id,
                                onSelect = { selectedFrameId = frame.id },
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                            )
                        }
                        if (rowFrames.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Continue Button
            Button(
                onClick = { onContinueClick(selectedFrameId) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .shadow(
                        elevation = 10.dp,
                        shape = RoundedCornerShape(30.dp),
                        spotColor = Color.Black.copy(alpha = 0.1f)
                    ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryColor,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text(
                    text = "Continue to Camera",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Default,
                        fontWeight = FontWeight.Medium,
                        fontSize = 18.sp,
                        letterSpacing = 0.45.sp,
                        color = Color.White
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun FrameCard(
    frame: FrameItem,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (isSelected) AccentColor else Color(0xFFE8E3DD)
    val borderWidth = 1.8.dp
    val shadowElevation = if (isSelected) 7.5.dp else 1.5.dp

    Card(
        modifier = modifier
            .shadow(
                elevation = shadowElevation,
                shape = RoundedCornerShape(16.dp),
                spotColor = if (isSelected) AccentColor.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.1f)
            )
            .clickable(onClick = onSelect),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(borderWidth, borderColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            // Radio Indicator Top-Right
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .align(Alignment.TopEnd)
                    .border(
                        BorderStroke(
                            0.89.dp,
                            if (isSelected) PrimaryColor else LineColor
                        ),
                        shape = CircleShape
                    )
                    .background(
                        if (isSelected) PrimaryColor else Color.Transparent,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Color.White, CircleShape)
                    )
                }
            }

            // Thumbnail layout preview in center
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp)
                    .size(width = 86.dp, height = 90.dp),
                contentAlignment = Alignment.Center
            ) {
                val frameBitmap = remember(frame.imageUri) {
                    frame.imageUri?.let { loadRotatedBitmap(it) }
                }
                if (frameBitmap != null) {
                    Image(
                        bitmap = frameBitmap.asImageBitmap(),
                        contentDescription = frame.title,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(9.dp)),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    ThumbnailPreview(type = frame.layoutType)
                }
            }

            // Title and Subtitle at bottom
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = frame.title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontFamily = FontFamily.Default,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = DarkTextColor
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = frame.subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = FontFamily.Default,
                        fontWeight = FontWeight.Normal,
                        fontSize = 11.sp,
                        color = SubtitleColor
                    ),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun ThumbnailPreview(type: FrameLayoutType) {
    Box(
        modifier = Modifier
            .shadow(1.35.dp, RoundedCornerShape(9.dp))
            .background(LineColor, RoundedCornerShape(9.dp))
            .border(3.2.dp, Color.White, RoundedCornerShape(9.dp))
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (type) {
            FrameLayoutType.SINGLE_PORTRAIT, FrameLayoutType.CLASSIC_PORTRAIT -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 7.2.dp, vertical = 6.dp)
                        .background(Color(0xFFE8E3DD), RoundedCornerShape(5.4.dp))
                )
            }
            FrameLayoutType.VERTICAL_2, FrameLayoutType.DUO_SQUARE -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .background(Color(0xFFE8E3DD), RoundedCornerShape(4.dp))
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .background(Color(0xFFE8E3DD), RoundedCornerShape(4.dp))
                    )
                }
            }
            FrameLayoutType.VERTICAL_3, FrameLayoutType.PHOTO_STRIP -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    repeat(3) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .background(Color(0xFFE8E3DD), RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
            FrameLayoutType.VERTICAL_4, FrameLayoutType.FOUR_GRID -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    repeat(4) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .background(Color(0xFFE8E3DD), RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
            FrameLayoutType.GRID_2X2 -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(Color(0xFFE8E3DD), RoundedCornerShape(2.dp))
                        )
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(Color(0xFFE8E3DD), RoundedCornerShape(2.dp))
                        )
                    }
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(Color(0xFFE8E3DD), RoundedCornerShape(2.dp))
                        )
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(Color(0xFFE8E3DD), RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FrameSelectionScreenPreview() {
    SnaphoriaFiksTheme {
        FrameSelectionScreen(onBackClick = {}, onContinueClick = {})
    }
}

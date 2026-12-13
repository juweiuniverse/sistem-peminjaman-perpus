package com.example.snaphoriafiks.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BgColor = Color(0xFFFAFAF8)
val PrimaryColor = Color(0xFF8C7D70)
val SubtitleColor = Color(0xFFA69585)
val DarkTextColor = Color(0xFF4A4036)
val AccentColor = Color(0xFFC1A792)
val LineColor = Color(0xFFD4C3B3)

@Composable
fun GuestScreen(
    viewModel: SnaphoriaViewModel,
    onStartSession: () -> Unit,
    onAdminClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        val isLandscape = maxWidth > maxHeight

        // Decorative corner borders
        Box(
            modifier = Modifier
                .padding(24.dp)
                .size(48.dp)
                .align(Alignment.TopStart)
                .border(
                    BorderStroke(0.9.dp, AccentColor.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(topStart = 20.dp)
                )
        )
        Box(
            modifier = Modifier
                .padding(24.dp)
                .size(48.dp)
                .align(Alignment.TopEnd)
                .border(
                    BorderStroke(0.9.dp, AccentColor.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(topEnd = 20.dp)
                )
        )
        Box(
            modifier = Modifier
                .padding(24.dp)
                .size(48.dp)
                .align(Alignment.BottomStart)
                .border(
                    BorderStroke(0.9.dp, AccentColor.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(bottomStart = 20.dp)
                )
        )
        Box(
            modifier = Modifier
                .padding(24.dp)
                .size(48.dp)
                .align(Alignment.BottomEnd)
                .border(
                    BorderStroke(0.9.dp, AccentColor.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(bottomEnd = 20.dp)
                )
        )

        // Top Right Admin Button
        IconButton(
            onClick = onAdminClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
                .size(44.dp)
                .shadow(2.dp, CircleShape)
                .background(Color.White, CircleShape)
                .border(0.9.dp, LineColor, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.AdminPanelSettings,
                contentDescription = "Admin Portal",
                tint = PrimaryColor,
                modifier = Modifier.size(22.dp)
            )
        }

        if (isLandscape) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                // Left Column: Wedding Names & Subtitle
                Column(
                    modifier = Modifier.weight(1.2f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "WELCOME TO THE WEDDING OF",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp,
                            letterSpacing = 2.sp,
                            color = SubtitleColor
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    val names = viewModel.activeEventName.split("&")
                    val firstName = names.getOrNull(0)?.trim() ?: "Sarah"
                    val secondName = names.getOrNull(1)?.trim() ?: "James"

                    Text(
                        text = firstName,
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 36.sp,
                            color = DarkTextColor
                        ),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "&",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 24.sp,
                            color = AccentColor
                        ),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = secondName,
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Medium,
                            fontSize = 36.sp,
                            color = DarkTextColor
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = viewModel.activeEventDate.uppercase(),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Normal,
                            fontSize = 13.sp,
                            letterSpacing = 1.2.sp,
                            color = PrimaryColor
                        ),
                        textAlign = TextAlign.Center
                    )
                }

                // Right Column: Start Session Action & Footer
                Column(
                    modifier = Modifier.weight(0.8f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Button(
                        onClick = onStartSession,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .shadow(8.dp, CircleShape),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor),
                        shape = CircleShape
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Start Photo Session", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Medium)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Powered by SNAPHORIA",
                        style = MaterialTheme.typography.bodySmall.copy(color = SubtitleColor, fontSize = 11.sp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            // Portrait Mode Layout
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "WELCOME TO THE WEDDING OF",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        letterSpacing = 2.4.sp,
                        color = SubtitleColor
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                val names = viewModel.activeEventName.split("&")
                val firstName = names.getOrNull(0)?.trim() ?: "Sarah"
                val secondName = names.getOrNull(1)?.trim() ?: "James"

                Text(
                    text = firstName,
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Medium,
                        fontSize = 44.sp,
                        color = DarkTextColor
                    ),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "&",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 28.sp,
                        color = AccentColor
                    ),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = secondName,
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Medium,
                        fontSize = 44.sp,
                        color = DarkTextColor
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    HorizontalDivider(modifier = Modifier.width(40.dp), color = LineColor)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = viewModel.activeEventDate.uppercase(),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 13.sp,
                            letterSpacing = 1.2.sp,
                            color = PrimaryColor
                        )
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    HorizontalDivider(modifier = Modifier.width(40.dp), color = LineColor)
                }

                Spacer(modifier = Modifier.height(40.dp))

                Button(
                    onClick = onStartSession,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, CircleShape),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor),
                    shape = CircleShape
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Start Photo Session", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Medium)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Powered by SNAPHORIA",
                    style = MaterialTheme.typography.bodySmall.copy(color = SubtitleColor, fontSize = 11.sp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

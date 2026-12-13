package com.example.snaphoriafiks.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snaphoriafiks.ui.theme.DarkTextColor
import com.example.snaphoriafiks.ui.theme.PrimaryColor
import com.example.snaphoriafiks.ui.theme.SubtitleColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssetManagerScreen(
    viewModel: SnaphoriaViewModel,
    onNavigateDashboard: () -> Unit,
    onNavigateAssetManager: () -> Unit,
    onNavigateCreateEvent: () -> Unit,
    onNavigateManageEvents: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    var selectedTab by remember { mutableStateOf("Backgrounds") }
    var showAddDialog by remember { mutableStateOf(false) }

    var newAssetName by remember { mutableStateOf("") }
    var newAssetExtra by remember { mutableStateOf("") }
    var selectedImagePath by remember(showAddDialog) { mutableStateOf<String?>(null) }
    var selectedFrameLayout by remember(showAddDialog) { mutableStateOf(FrameLayoutType.VERTICAL_2) }
    var selectedBgColor by remember(showAddDialog) { mutableStateOf(Color(0xFFFADADD)) }

    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            val savedPath = savePickedImageToInternalStorage(context, it, selectedTab.lowercase())
            if (savedPath != null) {
                selectedImagePath = savedPath
            }
        }
    }

    AdminScaffold(
        currentRoute = "admin_assets",
        onNavigateDashboard = onNavigateDashboard,
        onNavigateAssetManager = onNavigateAssetManager,
        onNavigateCreateEvent = onNavigateCreateEvent,
        onNavigateManageEvents = onNavigateManageEvents,
        onLogout = onLogout,
        modifier = modifier
    ) { isWide ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(if (isWide) 32.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            // Header & Upload Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Asset Manager",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Light,
                            fontSize = if (isWide) 30.sp else 24.sp,
                            color = DarkTextColor
                        )
                    )
                    Text(
                        text = "Manage frames, backgrounds, and stickers for your events.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = PrimaryColor,
                            fontSize = 14.sp
                        )
                    )
                }

                Button(
                    onClick = { showAddDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Icon(imageVector = Icons.Default.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Upload", color = Color.White, fontWeight = FontWeight.Medium)
                }
            }

            // Tabs List (Frames, Backgrounds, Stickers)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(0.9.dp, Color(0xFFE8E3DD)), shape = RoundedCornerShape(0.dp)),
                horizontalArrangement = Arrangement.Start
            ) {
                listOf("Frames", "Backgrounds", "Stickers").forEach { tab ->
                    val isSelected = selectedTab == tab
                    val textColor = if (isSelected) DarkTextColor else PrimaryColor
                    val borderColor = if (isSelected) PrimaryColor else Color.Transparent

                    TextButton(
                        onClick = { selectedTab = tab },
                        shape = RoundedCornerShape(0.dp),
                        modifier = Modifier
                            .border(BorderStroke(if (isSelected) 2.dp else 0.dp, borderColor))
                            .padding(horizontal = 20.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = tab,
                            color = textColor,
                            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                            fontSize = 15.sp
                        )
                    }
                }
            }

            // Asset Grid based on Selected Tab
            when (selectedTab) {
                "Frames" -> {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        viewModel.frames.forEach { frame ->
                            Card(
                                modifier = Modifier
                                    .width(200.dp)
                                    .shadow(1.5.dp, RoundedCornerShape(16.dp)),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                border = BorderStroke(0.9.dp, Color(0xFFE8E3DD))
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    val frameBitmap = remember(frame.imageUri) {
                                        frame.imageUri?.let { loadRotatedBitmap(it) }
                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(120.dp)
                                            .background(Color(0xFFF5F2ED), RoundedCornerShape(10.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (frameBitmap != null) {
                                            Image(
                                                bitmap = frameBitmap.asImageBitmap(),
                                                contentDescription = frame.title,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .clip(RoundedCornerShape(10.dp)),
                                                contentScale = ContentScale.Crop
                                            )
                                        } else {
                                            Icon(imageVector = Icons.Default.Crop, contentDescription = null, tint = PrimaryColor, modifier = Modifier.size(36.dp))
                                        }
                                    }
                                    Text(frame.title, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = DarkTextColor)
                                    Text(frame.subtitle, fontSize = 12.sp, color = SubtitleColor)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Switch(
                                            checked = frame.isActive,
                                            onCheckedChange = { viewModel.toggleFrameActive(frame.id) }
                                        )
                                        IconButton(onClick = { viewModel.removeFrame(frame.id) }) {
                                            Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                "Backgrounds" -> {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        viewModel.backgrounds.forEach { bg ->
                            Card(
                                modifier = Modifier
                                    .width(200.dp)
                                    .shadow(1.5.dp, RoundedCornerShape(16.dp)),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                border = BorderStroke(0.9.dp, Color(0xFFE8E3DD))
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    val bgBitmap = remember(bg.imageUri) {
                                        bg.imageUri?.let { loadRotatedBitmap(it) }
                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(120.dp)
                                            .background(bg.color, RoundedCornerShape(10.dp))
                                            .border(BorderStroke(0.5.dp, Color(0xFFE8E3DD)), RoundedCornerShape(10.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (bgBitmap != null) {
                                            Image(
                                                bitmap = bgBitmap.asImageBitmap(),
                                                contentDescription = bg.name,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .clip(RoundedCornerShape(10.dp)),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                    }
                                    Text(bg.name, fontWeight = FontWeight.Medium, fontSize = 15.sp, color = DarkTextColor)
                                    Text("Background", fontSize = 12.sp, color = SubtitleColor)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Switch(
                                            checked = bg.isActive,
                                            onCheckedChange = { viewModel.toggleBackgroundActive(bg.id) }
                                        )
                                        IconButton(onClick = { viewModel.removeBackground(bg.id) }) {
                                            Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                "Stickers" -> {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        viewModel.stickers.forEach { sticker ->
                            Card(
                                modifier = Modifier
                                    .width(150.dp)
                                    .shadow(1.5.dp, RoundedCornerShape(16.dp)),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                border = BorderStroke(0.9.dp, Color(0xFFE8E3DD))
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    val stickerBitmap = remember(sticker.imageUri) {
                                        sticker.imageUri?.let { loadRotatedBitmap(it) }
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(72.dp)
                                            .background(Color(0xFFF5F2ED), RoundedCornerShape(12.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (stickerBitmap != null) {
                                            Image(
                                                bitmap = stickerBitmap.asImageBitmap(),
                                                contentDescription = sticker.name,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(4.dp)
                                                    .clip(RoundedCornerShape(8.dp)),
                                                contentScale = ContentScale.Fit
                                            )
                                        } else {
                                            Text(sticker.emoji, fontSize = 32.sp)
                                        }
                                    }
                                    Text(sticker.name, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = DarkTextColor, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Switch(
                                            checked = sticker.isActive,
                                            onCheckedChange = { viewModel.toggleStickerActive(sticker.id) }
                                        )
                                        IconButton(onClick = { viewModel.removeSticker(sticker.id) }) {
                                            Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Add Asset Dialog
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = {
                newAssetName = ""
                newAssetExtra = ""
                selectedImagePath = null
                showAddDialog = false
            },
            title = { Text("Add New $selectedTab", fontFamily = FontFamily.Serif, color = DarkTextColor) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Enter details for the new $selectedTab asset:", color = PrimaryColor)

                    OutlinedTextField(
                        value = newAssetName,
                        onValueChange = { newAssetName = it },
                        placeholder = { Text(if (selectedTab == "Stickers") "Sticker Name (e.g. Vintage Heart)" else "Asset Name (e.g. Royal Gold)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true
                    )

                    if (selectedTab == "Frames" || selectedTab == "Backgrounds") {
                        OutlinedTextField(
                            value = newAssetExtra,
                            onValueChange = { newAssetExtra = it },
                            placeholder = { Text("Subtitle or Description") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true
                        )
                    }

                    // Interactive Upload Box with Dashed Border
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(Color(0xFFFAF8F5), RoundedCornerShape(12.dp))
                            .drawBehind {
                                drawRoundRect(
                                    color = Color(0xFFCCC5B9),
                                    style = Stroke(
                                        width = 2.dp.toPx(),
                                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                                    ),
                                    cornerRadius = CornerRadius(12.dp.toPx())
                                )
                            }
                            .clickable { launcher.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        val bitmap = remember(selectedImagePath) {
                            selectedImagePath?.let { loadRotatedBitmap(it) }
                        }
                        if (bitmap != null) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Image(
                                    bitmap = bitmap.asImageBitmap(),
                                    contentDescription = "Uploaded Asset",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = if (selectedTab == "Stickers") ContentScale.Fit else ContentScale.Crop
                                )
                                Surface(
                                    onClick = { launcher.launch("image/*") },
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(6.dp),
                                    shape = RoundedCornerShape(6.dp),
                                    color = Color.Black.copy(alpha = 0.6f),
                                    contentColor = Color.White
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(12.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Change Image", fontSize = 10.sp, fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CloudUpload,
                                    contentDescription = null,
                                    tint = PrimaryColor,
                                    modifier = Modifier.size(32.dp)
                                )
                                Text(
                                    text = "Tap to upload image",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = DarkTextColor
                                )
                                Text(
                                    text = "PNG, JPG, or WEBP",
                                    fontSize = 11.sp,
                                    color = SubtitleColor
                                )
                            }
                        }
                    }

                    if (selectedTab == "Frames") {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Photo Slot Layout:", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = DarkTextColor)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(
                                    "2 Photos" to FrameLayoutType.VERTICAL_2,
                                    "3 Photos" to FrameLayoutType.VERTICAL_3,
                                    "4 Photos" to FrameLayoutType.VERTICAL_4,
                                    "2x2 Grid" to FrameLayoutType.GRID_2X2
                                ).forEach { (label, layout) ->
                                    val isSelected = selectedFrameLayout == layout
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { selectedFrameLayout = layout },
                                        label = { Text(label, fontSize = 12.sp) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = PrimaryColor,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }
                    } else if (selectedTab == "Backgrounds") {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Optional Preset Color:", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = DarkTextColor)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                listOf(
                                    Color(0xFFFADADD), Color(0xFFB0C4DE), Color(0xFFBBC7BA),
                                    Color(0xFFE6D5C3), Color(0xFFFAFAF8), Color(0xFFFFFFFF)
                                ).forEach { color ->
                                    val isSel = selectedBgColor == color
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(color, CircleShape)
                                            .border(
                                                BorderStroke(if (isSel) 2.dp else 1.dp, if (isSel) PrimaryColor else Color(0xFFE8E3DD)),
                                                CircleShape
                                            )
                                            .clickable { selectedBgColor = color }
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                val isAddEnabled = newAssetName.isNotBlank() && when (selectedTab) {
                    "Frames" -> !selectedImagePath.isNullOrBlank()
                    "Stickers" -> !selectedImagePath.isNullOrBlank()
                    "Backgrounds" -> !selectedImagePath.isNullOrBlank() || selectedBgColor != Color.Unspecified
                    else -> false
                }

                Button(
                    onClick = {
                        if (isAddEnabled) {
                            when (selectedTab) {
                                "Frames" -> viewModel.addFrame(
                                    newAssetName,
                                    newAssetExtra.ifBlank { "Custom Frame" },
                                    selectedFrameLayout,
                                    selectedImagePath
                                )
                                "Backgrounds" -> viewModel.addBackground(
                                    newAssetName,
                                    selectedBgColor,
                                    selectedImagePath
                                )
                                "Stickers" -> viewModel.addSticker(
                                    "🖼️",
                                    newAssetName,
                                    selectedImagePath
                                )
                            }
                            newAssetName = ""
                            newAssetExtra = ""
                            selectedImagePath = null
                            showAddDialog = false
                        }
                    },
                    enabled = isAddEnabled,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor)
                ) {
                    Text("Add Asset")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    newAssetName = ""
                    newAssetExtra = ""
                    selectedImagePath = null
                    showAddDialog = false
                }) {
                    Text("Cancel", color = PrimaryColor)
                }
            }
        )
    }
}

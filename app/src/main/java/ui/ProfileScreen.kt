package com.example.assgn_from_salman.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InstagramProfileScreen() {
    // State for bottom sheet
    val bottomSheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Top App Bar
        TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "cassyongg",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Text(
                        text = " ▼",
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                }
            },
            actions = {
                TextButton(onClick = {
                    showBottomSheet = true
                }) {
                    Text("⋯", fontSize = 20.sp, color = Color.Black)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.White
            )
        )

        // Profile Content
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Profile Info Section
            ProfileInfoSection()

            Spacer(modifier = Modifier.height(16.dp))

            // Bio Section
            BioSection()

            Spacer(modifier = Modifier.height(16.dp))

            // Action Buttons
            ActionButtons()

            Spacer(modifier = Modifier.height(16.dp))

            // Story Highlights
            StoryHighlights()

            Spacer(modifier = Modifier.height(16.dp))

            // Tab Row
            PostsTabRow()

            Spacer(modifier = Modifier.height(8.dp))

            // Posts Grid
            PostsGrid()
        }
    }

    // Bottom Sheet for menu options
    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = bottomSheetState,
            containerColor = Color.White,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(vertical = 8.dp)
                        .width(40.dp)
                        .height(4.dp)
                        .background(Color.Gray, RoundedCornerShape(2.dp))
                )
            }
        ) {
            MenuBottomSheetContent(
                onDismiss = { showBottomSheet = false }
            )
        }
    }
}

@Composable
fun ProfileInfoSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Profile Picture
        Box(
            modifier = Modifier
                .size(88.dp)
                .clip(CircleShape)
                .border(2.dp, Color.LightGray, CircleShape)
        ) {
            val context = LocalContext.current

            // Try to get the drawable resource ID dynamically
            val resourceId = context.resources.getIdentifier(
                "profile_picture",
                "drawable",
                context.packageName
            )

            if (resourceId != 0) {
                // If resource found, use it
                Image(
                    painter = painterResource(id = resourceId),
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                // Fallback if resource not found
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF0F0F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "👤",
                        fontSize = 40.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(24.dp))

        // Stats
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem(count = "30", label = "Posts")
            StatItem(count = "1.2K", label = "Followers")
            StatItem(count = "890", label = "Following")
        }
    }
}

@Composable
fun StatItem(count: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = count,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun BioSection() {
    val context = LocalContext.current

    Column {
        Text(
            text = "Cassandra",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "💻 Software Developer\n📱 Android Enthusiast\n🚀 Tech Explorer",
            fontSize = 14.sp,
            color = Color.Black,
            lineHeight = 18.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "github.com/CassYong",
            fontSize = 14.sp,
            color = Color(0xFF0066CC),
            modifier = Modifier.clickable {
                // Create an Intent to open the GitHub profile
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/CassYong"))
                context.startActivity(intent)
            }
        )
    }
}

@Composable
fun ActionButtons() {
    // State to track if user is following
    var isFollowing by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Follow/Unfollow Button with dynamic behavior
        if (isFollowing) {
            // Unfollow state - outlined button with gray colors
            OutlinedButton(
                onClick = { isFollowing = false },
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                border = ButtonDefaults.outlinedButtonBorder.copy(
                    width = 1.dp,
                    brush = androidx.compose.ui.graphics.SolidColor(Color.Gray)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Following",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        } else {
            // Follow state - filled blue button
            Button(
                onClick = { isFollowing = true },
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0095F6)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Follow",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }

        OutlinedButton(
            onClick = { },
            modifier = Modifier
                .weight(1f)
                .height(36.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Black
            ),
            border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Message",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        OutlinedButton(
            onClick = { },
            modifier = Modifier
                .size(36.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Black
            ),
            border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
            shape = RoundedCornerShape(8.dp),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = "▼",
                fontSize = 12.sp,
                color = Color.Black
            )
        }
    }
}

@Composable
fun StoryHighlights() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        repeat(4) { index ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.LightGray, CircleShape)
                        .background(Color(0xFFF5F5F5)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = when(index) {
                            0 -> "📸"
                            1 -> "✈️"
                            2 -> "☕"
                            else -> "💼"
                        },
                        fontSize = 24.sp
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = when(index) {
                        0 -> "Photos"
                        1 -> "Travel"
                        2 -> "Coffee"
                        else -> "Work"
                    },
                    fontSize = 12.sp,
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
fun GridIcon() {
    Box(
        modifier = Modifier.size(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "⊞",
            fontSize = 18.sp,
            color = Color.Black
        )
    }
}

@Composable
fun PostsTabRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 55.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Posts Grid Icon (Active) - Using custom grid icon
        GridIcon()

        // Reels/Video Icon (Inactive)
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Reels",
            modifier = Modifier.size(24.dp),
            tint = Color.Gray
        )

        // Tagged Posts Icon (Inactive)
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Tagged Posts",
            modifier = Modifier.size(24.dp),
            tint = Color.Gray
        )
    }
}

@Composable
fun PostsGrid() {
    val posts = remember {
        (1..30).map { "Post $it" }  // Increased from 9 to 30 posts
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.height(400.dp)  // Fixed height to enable scrolling
    ) {
        items(posts) { post ->
            Box(
                modifier = Modifier
                    .aspectRatio(1f)
                    .background(Color(0xFFE0E0E0)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📷",
                    fontSize = 30.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun MenuBottomSheetContent(onDismiss: () -> Unit) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        // Menu items
        val menuItems = listOf(
            MenuItemData("Restrict", Color.Red) {
                // Handle restrict action
                onDismiss()
            },
            MenuItemData("Block", Color.Red) {
                // Handle block action
                onDismiss()
            },
            MenuItemData("Report", Color.Red) {
                // Handle report action
                onDismiss()
            },
            MenuItemData("About this account", Color.Black) {
                // Handle about this account action
                onDismiss()
            },
            MenuItemData("See shared activity", Color.Black) {
                // Handle see shared activity action
                onDismiss()
            },
            MenuItemData("Hide your story", Color.Black) {
                // Handle hide your story action
                onDismiss()
            },
            MenuItemData("Remove follower", Color.Black) {
                // Handle remove follower action
                onDismiss()
            },
            MenuItemData("Copy profile URL", Color.Black) {
                // Handle copy profile URL action
                onDismiss()
            },
            MenuItemData("Share this profile", Color.Black) {
                // Handle share this profile action
                onDismiss()
            },
            MenuItemData("QR code", Color.Black) {
                // Handle QR code action
                onDismiss()
            }
        )

        menuItems.forEach { item ->
            MenuItemRow(
                text = item.text,
                textColor = item.color,
                onClick = item.onClick
            )
        }

        // Add bottom padding for safe area
        Spacer(modifier = Modifier.height(16.dp))
    }
}

data class MenuItemData(
    val text: String,
    val color: Color,
    val onClick: () -> Unit
)

@Composable
fun MenuItemRow(
    text: String,
    textColor: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            color = textColor,
            fontWeight = FontWeight.Normal
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun InstagramProfileScreenPreview() {
    InstagramProfileScreen()
}
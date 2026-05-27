package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(darkTheme = true) { // Forcing dark theme to match screenshot
                PlayStoreScreen()
            }
        }
    }
}

data class AppItem(
    val rank: Int,
    val title: String,
    val category: String,
    val rating: String,
    val extraInfo: String? = null,
    val iconColor: Color
)

val sampleApps = listOf(
    AppItem(1, "My Perfect Hotel", "Arcade • Simulation • Tycoon • Casual", "4.3 ★", null, Color(0xFF64B5F6)),
    AppItem(2, "MONOPOLY GO!", "Board • Casual", "4.6 ★", "Event • Ends in 1 day", Color(0xFFE57373)),
    AppItem(3, "Emoji Archer", "Casual", "", null, Color(0xFFFFD54F)),
    AppItem(4, "Street Life: Merge to Survive", "Casual", "4.1 ★", null, Color(0xFFFFB74D)),
    AppItem(5, "Roblox", "Adventure • Simulation • Sandbox", "4.4 ★", "Event • Ends in 4 days", Color(0xFF90A4AE)),
    AppItem(6, "Block Blast-Block puzzle game", "Puzzle • Block • Casual • Offline", "4.5 ★", null, Color(0xFF4DB6AC)),
    AppItem(7, "Get Colour - Water Sort Puzzle", "Puzzle • Casual • Offline", "", null, Color(0xFFBA68C8))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayStoreScreen() {
    var selectedTab by remember { mutableIntStateOf(1) } // Default to "Top charts"
    var selectedBottomNav by remember { mutableIntStateOf(0) } // Default to "Games"

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.PlayArrow, contentDescription = "Games") },
                    label = { Text("Games") },
                    selected = selectedBottomNav == 0,
                    onClick = { selectedBottomNav = 0 },
                    modifier = Modifier.testTag("nav_games")
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.List, contentDescription = "Apps") },
                    label = { Text("Apps") },
                    selected = selectedBottomNav == 1,
                    onClick = { selectedBottomNav = 1 },
                    modifier = Modifier.testTag("nav_apps")
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Menu, contentDescription = "Books") },
                    label = { Text("Books") },
                    selected = selectedBottomNav == 2,
                    onClick = { selectedBottomNav = 2 },
                    modifier = Modifier.testTag("nav_books")
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Tabs
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
                divider = { }
            ) {
                val tabs = listOf("For you", "Top charts", "Children", "Premium")
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) },
                        modifier = Modifier.testTag("tab_${title.lowercase().replace(" ", "_")}")
                    )
                }
            }

            // Filters
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = true,
                    onClick = { },
                    label = { Text("Top free") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Star, // Placeholder for check icon
                            contentDescription = null,
                            modifier = Modifier.size(FilterChipDefaults.IconSize)
                        )
                    },
                    modifier = Modifier.testTag("filter_top_free")
                )
                FilterChip(
                    selected = false,
                    onClick = { },
                    label = { Text("Categories") },
                    trailingIcon = { Text("▼", fontSize = 10.sp) },
                    modifier = Modifier.testTag("filter_categories")
                )
                FilterChip(
                    selected = false,
                    onClick = { },
                    label = { Text("New") },
                    modifier = Modifier.testTag("filter_new")
                )
            }

            // List of Apps
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp),
                modifier = Modifier.fillMaxSize().testTag("app_list")
            ) {
                items(sampleApps) { app ->
                    AppListItem(app = app)
                }
            }
        }
    }
}

@Composable
fun AppListItem(app: AppItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .testTag("app_item_${app.rank}"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = app.rank.toString(),
            modifier = Modifier.width(24.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.width(8.dp))

        // App Icon placeholder
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(app.iconColor),
            contentAlignment = Alignment.Center
        ) {
            Text(app.title.take(1), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = app.title,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = app.category,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (app.rating.isNotEmpty()) {
                    Text(
                        text = app.rating,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (app.extraInfo != null) {
                    if (app.rating.isNotEmpty()) {
                        Text(
                            text = " • ",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = app.extraInfo,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlayStoreScreenPreview() {
    MyApplicationTheme(darkTheme = true) {
        PlayStoreScreen()
    }
}

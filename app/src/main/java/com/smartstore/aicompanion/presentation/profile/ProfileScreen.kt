package com.smartstore.aicompanion.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartstore.aicompanion.presentation.components.AiInsightBanner
import com.smartstore.aicompanion.presentation.components.MetricPill
import com.smartstore.aicompanion.presentation.components.ScreenHeader

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(viewModel: ProfileViewModel = hiltViewModel()) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    var recommendationsEnabled by remember { mutableStateOf(true) }
    var offlineSyncEnabled by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ScreenHeader(
                title = "Profile",
                subtitle = "Preferences, loyalty context, and privacy controls."
            )
        }
        profile?.let { user ->
            item {
                Card(shape = RoundedCornerShape(8.dp)) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(user.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(user.email, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            MetricPill("Tier", user.loyaltyTier, Modifier.weight(1f))
                            MetricPill("Points", "${user.points}", Modifier.weight(1f))
                        }
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            user.preferences.forEach { preference ->
                                AssistChip(onClick = {}, label = { Text(preference) })
                            }
                        }
                    }
                }
            }
        }
        item {
            AiInsightBanner(
                title = "Personalization mode",
                message = "Current signals are fake and local. Firebase consent and remote profile sync are reserved behind TODO boundaries."
            )
        }
        item {
            ListItem(
                headlineContent = { Text("Personalized AI recommendations") },
                supportingContent = { Text("Uses fake local preference signals for now.") },
                leadingContent = { Icon(Icons.Default.Notifications, contentDescription = null) },
                trailingContent = {
                    Switch(checked = recommendationsEnabled, onCheckedChange = { recommendationsEnabled = it })
                }
            )
        }
        item {
            ListItem(
                headlineContent = { Text("Offline cart sync") },
                supportingContent = { Text("Room today, cloud sync later.") },
                leadingContent = { Icon(Icons.Default.Sync, contentDescription = null) },
                trailingContent = {
                    Switch(checked = offlineSyncEnabled, onCheckedChange = { offlineSyncEnabled = it })
                }
            )
        }
        item {
            ListItem(
                headlineContent = { Text("Privacy controls") },
                supportingContent = { Text("Ready for Firebase Auth, consent storage, and analytics preferences.") },
                leadingContent = { Icon(Icons.Default.PrivacyTip, contentDescription = null) }
            )
        }
        item {
            Text(
                "TODO: Add Firebase Auth, Firestore user profiles, OpenAI recommendation API, GraphQL product search, and analytics consent.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

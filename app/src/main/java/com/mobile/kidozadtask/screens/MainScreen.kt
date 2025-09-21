package com.mobile.kidozadtask.screens

import android.app.Activity
import android.widget.FrameLayout
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mobile.kidozadtask.ads.AdManager
import com.mobile.kidozadtask.viewmodel.AdViewModel

@Composable
fun MainScreen(adViewModel: AdViewModel = viewModel()) {
    val context = LocalContext.current
    val activity = context as Activity

    val adManager = remember { AdManager(adViewModel) }

    var bannerContainer by remember { mutableStateOf<FrameLayout?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .statusBarsPadding(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Interstitial:", modifier = Modifier.weight(1f))
            Button(onClick = { adManager.loadInterstitial(context) }) {
                Text("Load")
            }
            Button(onClick = { adManager.showInterstitial(activity) }) {
                Text("Show")
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Rewarded:", modifier = Modifier.weight(1f))
            Button(onClick = { adManager.loadRewarded(context) }) {
                Text("Load")
            }
            Button(onClick = { adManager.showRewarded(activity) }) {
                Text("Show")
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Banner:", modifier = Modifier.weight(1f))
            Button(onClick = { bannerContainer?.let { adManager.loadBanner(context, it) } }) {
                Text("Load")
            }
            Button(onClick = { bannerContainer?.let { adManager.closeBanner(it) } }) {
                Text("Close")
            }
        }

        AndroidView(
            factory = { ctx ->
                FrameLayout(ctx).also { bannerContainer = it }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        Text("Feedback:", style = MaterialTheme.typography.titleMedium)
        Surface(
            tonalElevation = 2.dp,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            LazyColumn(
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(adViewModel.logs) { log ->
                    Text("• $log", fontSize = 13.sp)
                }
            }
        }
    }
}

package com.mexiti.cronoapp.ui.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mexiti.cronoapp.R
import com.mexiti.cronoapp.ui.components.CronCard
import com.mexiti.cronoapp.ui.components.FloatButton
import com.mexiti.cronoapp.ui.components.MainTitle
import com.mexiti.cronoapp.viewmodel.DataViewModel
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController, dataVM: DataViewModel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = stringResource(id = R.string.app_name)) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )

        },
        floatingActionButton = {
            FloatButton {
                navController.navigate("AddView")
            }
        }
    ) {
        ContentHomeView(it = it, navController, dataVM)
    }
}

@Composable
fun ContentHomeView(
    it: PaddingValues,
    navController: NavController,
    dataVM: DataViewModel
) {
    Column(
        modifier = Modifier.padding(it)
    ) {
        val dataList by dataVM.cronoList.collectAsState(initial = emptyList())
        LazyColumn {
            items(dataList, key = { it.id }) { item ->
                val delete = SwipeAction(
                    icon = rememberVectorPainter(image = Icons.Default.Delete),
                    background = Color.Red,
                    onSwipe = {
                        dataVM.deleteCrono(item)
                    }
                )

                SwipeableActionsBox(
                    startActions = listOf(delete),
                    swipeThreshold = 150.dp
                ) {
                    CronCard(
                        title = item.title,
                        crono = formatTiempoHome(time = item.crono)
                    ) {
                        navController.navigate("EditView/${item.id}")
                    }
                }
            }
        }
    }
}

fun formatTiempoHome(time: Long): String {
    val seconds = (time / 20) % 60
    val minutes = (time / (20 * 60)) % 60
    val hours = (time / (20 * 60 * 60))
    return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
}
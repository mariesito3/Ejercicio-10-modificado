package com.mexiti.cronoapp.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mexiti.cronoapp.R
import com.mexiti.cronoapp.model.Cronos
import com.mexiti.cronoapp.ui.components.CircleButton
import com.mexiti.cronoapp.ui.components.MainIconButton
import com.mexiti.cronoapp.ui.components.MainTextField
import com.mexiti.cronoapp.ui.components.MainTitle
import com.mexiti.cronoapp.viewmodel.CronometroViewModel
import com.mexiti.cronoapp.viewmodel.DataViewModel
import java.util.Locale

@Composable
fun ContentAddView(it: PaddingValues,
                   navController: NavController,
                   cronometroVM: CronometroViewModel,
                   dataVM: DataViewModel
){
    val state = cronometroVM.state
    
    LaunchedEffect(state.cronometroActivo){
        cronometroVM.cronos()
    }

    Column(
        modifier = Modifier
            .padding(it)
            .padding(top = 30.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = formatTiempoAdd(cronometroVM.time),
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold)
            
        Row(horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 16.dp)
            ) {
            CircleButton(icon = painterResource(id = R.drawable.play_arrow_24),
                enabled= !state.cronometroActivo
            ) {
                cronometroVM.iniciar()
            }
            CircleButton(icon = painterResource(id = R.drawable.pause_24),
                enabled = state.cronometroActivo
            ) {
                cronometroVM.pausar()
            }
            CircleButton(icon = painterResource(id = R.drawable.stop_24),
                enabled= !state.cronometroActivo
            ) {
                cronometroVM.detener()
            }
            CircleButton(icon = painterResource(id = R.drawable.save_24),
                enabled = state.showSaveButton
            ) {
                cronometroVM.showTextField()
            }
        }

        if (state.showTextField) {
            MainTextField(
                value = state.title,
                onValueChange = { cronometroVM.onValue(it) },
                label = "Title"
            )

            Button(onClick = {
                dataVM.addCrono(
                    Cronos(
                        title = state.title,
                        crono = cronometroVM.time
                    )
                )
                navController.popBackStack()
            }) {
                Text(text = "Guardar")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddView(navController: NavController,
            cronometroVM: CronometroViewModel,
            dataVM: DataViewModel){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = stringResource(R.string.add_view) ) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.popBackStack()
                    }
                }
            )
        }
    ) {
        ContentAddView(it = it, navController = navController, cronometroVM, dataVM)
    }
}

fun formatTiempoAdd(time: Long): String {
    val seconds = (time / 20) % 60
    val minutes = (time / (20 * 60)) % 60
    val hours = (time / (20 * 60 * 60))
    return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
}
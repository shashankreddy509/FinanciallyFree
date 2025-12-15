package com.shashank.financially.free

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.shashank.financially.free.di.dataModule
import com.shashank.financially.free.di.viewModelModule
import com.shashank.financially.free.screens.Dashboard
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(dataModule, viewModelModule)
    }){
        MaterialTheme {
            Dashboard()
        }
    }
}
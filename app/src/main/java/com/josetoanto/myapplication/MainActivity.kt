package com.josetoanto.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.josetoanto.myapplication.core.di.AppContainer
import com.josetoanto.myapplication.core.navigation.NavigationWrapper
import com.josetoanto.myapplication.core.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        appContainer = AppContainer(applicationContext)

        setContent {
            MyApplicationTheme {
                NavigationWrapper(appContainer = appContainer)
            }
        }
    }
}
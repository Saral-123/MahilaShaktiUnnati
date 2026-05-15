package com.example.MahilaShaktiUnnati

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.MahilaShaktiUnnati.screens.AddMemberScreen
import com.example.MahilaShaktiUnnati.screens.DashboardScreen
import com.example.MahilaShaktiUnnati.screens.SavingsScreen
import com.example.MahilaShaktiUnnati.screens.AppNavigation

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNavigation()
        }
    }
}
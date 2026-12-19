package com.wiquert.progresa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.wiquert.progresa.ui.navigation.NavigationDestinations
import com.wiquert.progresa.ui.student.form.StudentFormScreen
import com.wiquert.progresa.ui.student.list.StudentListScreen
import com.wiquert.progresa.ui.theme.ProgresaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProgresaTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = NavigationDestinations.STUDENT_LIST,
                        modifier = Modifier.padding(innerPadding)
                        ) {
                        composable(NavigationDestinations.STUDENT_LIST) {
                            StudentListScreen(
                            onAddClick = {
                                navController.navigate(NavigationDestinations.STUDENT_FORM)
                            })
                        }
                        composable(NavigationDestinations.STUDENT_FORM) {
                            StudentFormScreen(
                            onSaved = { navController.popBackStack() },
                            onBack  = { navController.popBackStack() }
                        ) }
                    }
                }
            }
        }
    }
}
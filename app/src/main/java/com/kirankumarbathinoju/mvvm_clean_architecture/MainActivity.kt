package com.kirankumarbathinoju.mvvm_clean_architecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kirankumarbathinoju.mvvm_clean_architecture.presentation.ui.screen.CreatePostScreen
import com.kirankumarbathinoju.mvvm_clean_architecture.presentation.ui.screen.PostListScreen
import com.kirankumarbathinoju.mvvm_clean_architecture.presentation.viewmodel.PostViewModel
import com.kirankumarbathinoju.mvvm_clean_architecture.ui.theme.MVVM_SampleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVM_SampleTheme {
                val navController = rememberNavController()
                Scaffold { paddingValues ->
                    NavHost(
                        navController = navController,
                        startDestination = "users",
                        Modifier.padding(paddingValues)
                    ) {
                        composable("users") {
                            PostListScreen(
                                viewModel = viewModel,
                                onNavigateToPost = {
                                    navController.navigate("createPost")
                                }
                            )
                        }

                        composable("createPost") {
                            CreatePostScreen(
                                viewModel = viewModel,
                                onBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
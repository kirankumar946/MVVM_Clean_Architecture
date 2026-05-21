package com.kirankumarbathinoju.mvvm_clean_architecture.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kirankumarbathinoju.mvvm_clean_architecture.presentation.viewmodel.PostViewModel
import com.kirankumarbathinoju.mvvm_clean_architecture.utils.Resource

/**
 * Entry point for the Create Post screen.
 * Observes [PostViewModel.postState] for the creation result.
 */
@Composable
fun CreatePostScreen(viewModel: PostViewModel, onBack: () -> Unit) {
    val state by viewModel.postState.collectAsState()
    CreatePostContent(
        state = state,
        onBack = onBack,
        onCreatePost = { title, body -> viewModel.createPost(title, body) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePostContent(
    state: Resource<*>?,
    onBack: () -> Unit,
    onCreatePost: (String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state) {
        if (state is Resource.Success) {
            snackbarHostState.showSnackbar("Post created successfully!")
            title = ""
            body = ""
        } else if (state is Resource.Error) {
            snackbarHostState.showSnackbar("Error: ${state.message}")
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Post", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Title, contentDescription = null) },
                    singleLine = true
                )

                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("Body") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    leadingIcon = {
                        Icon(
                            Icons.Default.Description,
                            contentDescription = null,
                            modifier = Modifier.padding(bottom = 100.dp)
                        )
                    }
                )

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        if (title.isNotBlank() && body.isNotBlank()) {
                            onCreatePost(title, body)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = state !is Resource.Loading && title.isNotBlank() && body.isNotBlank()
                ) {
                    Icon(Icons.Default.Create, contentDescription = null)
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Text("Submit Post")
                }
            }

            if (state is Resource.Loading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}
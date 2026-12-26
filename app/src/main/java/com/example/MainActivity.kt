package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.local.SearakDatabase
import com.example.data.remote.CatalogPriceSyncService
import com.example.data.remote.CloudUserRepository
import com.example.data.remote.authStateFlow
import com.example.data.remote.signOutUser
import com.example.data.repository.SearakRepository
import com.example.ui.SearakApp
import com.example.ui.screens.AuthScreen
import com.example.ui.theme.SearakTheme
import com.example.ui.viewmodel.SearakViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SearakTheme {
                AppContent()
            }
        }
    }
}

@Composable
private fun AppContent() {
    val auth = remember { Firebase.auth }
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser
    var isGuestMode by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(user?.uid) {
        if (user != null) {
            isGuestMode = false
        }
    }

    when {
        user != null -> {
            val uid = user.uid
            val context = LocalContext.current
            val scope = rememberCoroutineScope()
            val credentialManager = remember(context) { CredentialManager.create(context) }

            key(uid) {
                val viewModel: SearakViewModel = viewModel(
                    key = uid,
                    factory = viewModelFactory {
                        initializer {
                            val app = checkNotNull(this[APPLICATION_KEY]) {
                                "APPLICATION_KEY missing from CreationExtras"
                            }
                            val databaseId = app.getString(R.string.firestore_database_id)
                            val firestore = FirebaseFirestore.getInstance(databaseId)
                            val localDb = SearakDatabase.getInstance(app)
                            SearakViewModel(
                                repository = SearakRepository(localDb.searakDao()),
                                cloudRepository = CloudUserRepository(firestore, uid),
                                authDisplayName = user.displayName.orEmpty(),
                                authEmail = user.email.orEmpty(),
                                isGuestMode = false,
                                catalogSyncService = CatalogPriceSyncService(firestore)
                            )
                        }
                    }
                )
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                SearakTheme(darkTheme = uiState.isDarkMode) {
                    SearakApp(
                        uiState = uiState,
                        viewModel = viewModel,
                        onSignOut = {
                            signOutUser(
                                credentialManager = credentialManager,
                                scope = scope
                            )
                        }
                    )
                }
            }
        }

        isGuestMode -> {
            key("guest") {
                val viewModel: SearakViewModel = viewModel(
                    key = "guest",
                    factory = viewModelFactory {
                        initializer {
                            val app = checkNotNull(this[APPLICATION_KEY]) {
                                "APPLICATION_KEY missing from CreationExtras"
                            }
                            val databaseId = app.getString(R.string.firestore_database_id)
                            val firestore = FirebaseFirestore.getInstance(databaseId)
                            val localDb = SearakDatabase.getInstance(app)
                            SearakViewModel(
                                repository = SearakRepository(localDb.searakDao()),
                                cloudRepository = null,
                                isGuestMode = true,
                                catalogSyncService = CatalogPriceSyncService(firestore)
                            )
                        }
                    }
                )
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                SearakTheme(darkTheme = uiState.isDarkMode) {
                    SearakApp(
                        uiState = uiState,
                        viewModel = viewModel,
                        onSignOut = { isGuestMode = false },
                        onSignInFromGuest = { isGuestMode = false }
                    )
                }
            }
        }

        else -> {
            AuthScreen(
                onAuthSuccess = { isGuestMode = false },
                onContinueAsGuest = { isGuestMode = true }
            )
        }
    }
}

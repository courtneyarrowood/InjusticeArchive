package com.example.injusticearchive

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.credentials.exceptions.GetCredentialCancellationException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun SignInScreen(
    activity: Activity,
    onSignInSuccess: () -> Unit
) {
    val scope = rememberCoroutineScope()

    var isLoading by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Injustice Archive",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Sign in to access your cloud data.")

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            enabled = !isLoading,
            onClick = {
                isLoading = true
                errorMessage = null

                scope.launch {
                    try {
                        GoogleAuthHelper.signIn(activity)
                            .addOnCompleteListener { task ->
                                isLoading = false

                                if (task.isSuccessful &&
                                    GoogleAuthHelper.isSignedIn()
                                ) {
                                    onSignInSuccess()
                                } else {
                                    errorMessage =
                                        task.exception?.localizedMessage
                                            ?: "Sign-in failed."
                                }
                            }
                    } catch (e: GetCredentialCancellationException) {
                        isLoading = false
                        errorMessage = "Sign-in cancelled."
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        isLoading = false
                        errorMessage =
                            e.localizedMessage ?: "Sign-in failed."
                    }
                }
            }
        ) {
            Text(
                if (isLoading) "Signing in..."
                else "Sign in with Google"
            )
        }

        errorMessage?.let {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
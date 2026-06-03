package com.fh.msd.ue4fhjoanneumapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.fh.msd.ue4fhjoanneumapp.composables.PageContainer
import com.fh.msd.ue4fhjoanneumapp.constants.Pages
import com.fh.msd.ue4fhjoanneumapp.ui.theme.UE4FHJOANNEUMAPPTheme
import com.fh.msd.ue4fhjoanneumapp.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UE4FHJOANNEUMAPPTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(), containerColor = Color.White, contentColor = Color.Black
                ) { innerPadding ->
                    Root(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Root(modifier: Modifier = Modifier, authViewModel: AuthViewModel = AuthViewModel()) {
    val list = remember { mutableStateListOf(Pages.LOGIN) }
    val currentPage = list.last()

    PageContainer(modifier, authViewModel.toastMessage.collectAsState().value) {
        when (currentPage) {
            Pages.LOGIN -> LoginPage(
                toRegister = { list.add(Pages.REGISTER) },
                toForgotPassword = { list.add(Pages.FORGOT_PASSWORD) },
                toDashBoard = { list.add(Pages.DASHBOARD) },
                login = { email, password -> authViewModel.login(email, password) }
            )


            Pages.REGISTER -> RegisterPage(
                toLogin = { list.add(Pages.LOGIN) },
                register = { firstName, lastName, email, password, confirmPassword, agreeTermsAndConditions ->
                    authViewModel.register(
                        firstName,
                        lastName,
                        email,
                        password,
                        confirmPassword,
                        agreeTermsAndConditions
                    )
                },
                back = { list.removeAt(list.size - 1) }
            )

            Pages.FORGOT_PASSWORD -> ForgotPasswordPage(
                resetPassword = { email -> authViewModel.forgotPassword(email) },
                back = { list.removeAt(list.size - 1) }
            )

            Pages.DASHBOARD -> DashboardPage(
                toLogin = { list.add(Pages.LOGIN) },
            )
        }
    }


}

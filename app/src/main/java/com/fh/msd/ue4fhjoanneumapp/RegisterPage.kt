package com.fh.msd.ue4fhjoanneumapp

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import com.fh.msd.ue4fhjoanneumapp.composables.ActionButton
import com.fh.msd.ue4fhjoanneumapp.composables.EditText
import com.fh.msd.ue4fhjoanneumapp.composables.Header
import com.fh.msd.ue4fhjoanneumapp.composables.IconData
import com.fh.msd.ue4fhjoanneumapp.composables.PasswordText
import com.fh.msd.ue4fhjoanneumapp.composables.SecondaryButton

data class Input(
    var text: String,
    val onChange: (newText: String) -> Unit,
    val placeholderText: String,
    val password: Boolean,
    val iconData: IconData? = null
)

@Composable
fun RegisterPage(
    modifier: Modifier = Modifier, toLogin: () -> Unit, toastMessage: String?, register: (
        firstName: String, lastName: String, email: String, password: String, confirmPassword: String, agreeTermsAndConditions: Boolean
    ) -> Unit, back: () -> Unit
) {
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var agreeTermsAndConditions by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current

    LaunchedEffect(toastMessage) {
        toastMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }

    val inputs = listOf(
        Input(
            firstName,
            { firstName = it },
            stringResource(R.string.til_register_firstname_hint),
            false,
            IconData(Icons.Filled.Person, "Person Icon")
        ),
        Input(
            lastName,
            { lastName = it },
            stringResource(R.string.til_register_lastname_hint),
            false,
            IconData(Icons.Filled.Person, "Person Icon")
        ),
        Input(
            email,
            { email = it },
            stringResource(R.string.et_login_email_hint),
            false,
            IconData(Icons.Filled.Email, "Email Icon")
        ),
        Input(
            password,
            { password = it },
            stringResource(R.string.et_login_password_hint),
            true,
        ),
        Input(
            confirmPassword,
            { confirmPassword = it },
            stringResource(R.string.til_register_confirmpassword_hint),
            true,
        ),
    )

    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Header(back, stringResource(R.string.tv_register_header_text))
        inputs.forEach {
            if (it.password) {
                PasswordText(
                    it.text,
                    it.onChange,
                    dimensionResource(R.dimen.et_padding),
                    it.placeholderText
                )
            } else {
                EditText(
                    it.text,
                    it.onChange,
                    dimensionResource(R.dimen.et_padding),
                    it.placeholderText,
                    it.iconData
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                agreeTermsAndConditions,
                { agreeTermsAndConditions = it },
                colors = CheckboxDefaults.colors().copy(
                    checkedBorderColor = colorResource(R.color.actionButtonColor),
                    checkedBoxColor = colorResource(R.color.actionButtonColor)
                )
            )
            Text(stringResource(R.string.cb_register_termsandcondition_text).substring(0, 15))
            Text(
                stringResource(R.string.cb_register_termsandcondition_text).substring(15),
                textDecoration = TextDecoration.Underline
            )
        }

        ActionButton(
            {
                register(
                    firstName, lastName, email, password, confirmPassword, agreeTermsAndConditions
                )
            }, stringResource(R.string.btn_register_register_text)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(
                dimensionResource(R.dimen.tv_padding)
            ),
        ) {
            Text(stringResource(R.string.tv_register_alreadyhaveanaccount_text))
            SecondaryButton(
                toLogin, stringResource(R.string.tv_register_login_text), Modifier.align(
                    Alignment.CenterVertically
                )
            )
        }
    }
}
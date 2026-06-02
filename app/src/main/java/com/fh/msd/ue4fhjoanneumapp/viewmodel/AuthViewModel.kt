package com.fh.msd.ue4fhjoanneumapp.viewmodel

import androidx.lifecycle.ViewModel
import com.fh.msd.ue4fhjoanneumapp.constants.FirebaseConstants
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {

    private val db = Firebase.firestore
    private val auth = FirebaseAuth.getInstance()
    private val _toastMessage = MutableStateFlow<String?>(null);
    val toastMessage = _toastMessage.asStateFlow()

    fun login(email: String, password: String) {
        _toastMessage.value = null
        if (email.isEmpty() || password.isEmpty()) {
            _toastMessage.value = "Invalid Values"
        } else {
            auth.signInWithEmailAndPassword(email, password).addOnSuccessListener {
                _toastMessage.value = "Successfully Logged In"
            }.addOnFailureListener { exception ->
                _toastMessage.value = exception.message ?: "Unknown Login Error"
            }
        }

    }

    fun register(
        firstname: String,
        lastName: String,
        email: String,
        password: String,
        confirmPassword: String,
        agreeTermsAndConditions: Boolean
    ) {
        _toastMessage.value = null
        if (firstname.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty() || password.length < 6 || (password != confirmPassword) || !agreeTermsAndConditions) {
            if (password.length < 6) {
                _toastMessage.value = "Passwords is to short, minimum 6 Chars"
            } else if ((password != confirmPassword)) {
                _toastMessage.value = "Passwords do not match"
            } else if (!agreeTermsAndConditions) {
                _toastMessage.value = "Accept Terms and Conditions!"
            } else {
                _toastMessage.value = "Invalid Values, fill out every input field"
            }
        } else {
            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener { authResult ->
                    authResult.user?.updateProfile(
                        UserProfileChangeRequest.Builder()
                            .setDisplayName("$firstname $lastName").build()
                    )
                    val firebaseConstants = FirebaseConstants()

                    val user = hashMapOf(
                        firebaseConstants.firstname to firstname,
                        firebaseConstants.lastname to lastName,
                        firebaseConstants.email to email,
                        firebaseConstants.uid to authResult.user?.uid
                    )

                    db.collection(firebaseConstants.userCollection).add(user)
                        .addOnSuccessListener {
                            _toastMessage.value = "Successfully Created Account"
                        }.addOnFailureListener { exception ->
                            _toastMessage.value = exception.message ?: "Unknown Register Error"
                        }

                }.addOnFailureListener { exception ->
                    _toastMessage.value = exception.message ?: "Unknown Register Error"
                }
        }
    }

    fun forgotPassword(email: String) {
        _toastMessage.value = null
        if (email.isEmpty()) {
            _toastMessage.value = "Provide a email"
        } else {
            auth.sendPasswordResetEmail(email).addOnSuccessListener {
                _toastMessage.value = "Check in your Email Box to reset your Password"
            }.addOnFailureListener { exception ->
                _toastMessage.value =
                    exception.message ?: "Unknown Error sending Password Reset Email"
            }
        }
    }
}
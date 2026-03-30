package com.example.labsheet10.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {
    private val _loginEmail = MutableStateFlow("")
    val loginEmail: StateFlow<String> = _loginEmail

    private val _loginPassword = MutableStateFlow("")
    val loginPassword: StateFlow<String> = _loginPassword

    fun onLoginEmailChange(email: String) { _loginEmail.value = email }
    fun onLoginPasswordChange(password: String) { _loginPassword.value = password }

    private val _signupName = MutableStateFlow("")
    val signupName: StateFlow<String> = _signupName

    private val _signupEmail = MutableStateFlow("")
    val signupEmail: StateFlow<String> = _signupEmail

    private val _signupPassword = MutableStateFlow("")
    val signupPassword: StateFlow<String> = _signupPassword

    private val _signupConfirmPassword = MutableStateFlow("")
    val signupConfirmPassword: StateFlow<String> = _signupConfirmPassword

    fun onSignupNameChange(name: String) { _signupName.value = name }
    fun onSignupEmailChange(email: String) { _signupEmail.value = email }
    fun onSignupPasswordChange(password: String) { _signupPassword.value = password }
    fun onSignupConfirmPasswordChange(password: String) { _signupConfirmPassword.value = password }
}

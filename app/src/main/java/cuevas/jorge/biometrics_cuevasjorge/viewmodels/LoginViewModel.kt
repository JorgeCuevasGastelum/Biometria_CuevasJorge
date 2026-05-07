package cuevas.jorge.biometrics_cuevasjorge.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import cuevas.jorge.biometrics_cuevasjorge.datastore.DataStoreManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class LoginViewModel(private val dataStoreManager: DataStoreManager) : ViewModel() {
    private val emailCredential = "correo@gmail.com"
    private val passwordCredential = "abc1234"

    val isLoggedIn = dataStoreManager.isLoggedinFlow
    val username = dataStoreManager.usernameFlow
    val biometricsEnabled = dataStoreManager.biometricsFlow

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError.asStateFlow()

    fun login(email: String, password: String) {
        if (email.lowercase() == emailCredential && password == passwordCredential) {
            viewModelScope.launch {
                dataStoreManager.saveSession(email)
                _loginError.value = null
            }
        } else {
            _loginError.value = "Credenciales incorrectas"
        }
    }

    fun loginWithBiometrics() {
        viewModelScope.launch {
            dataStoreManager.loginWithBiometrics()
        }
    }

    // Si biometria esta activa, solo marca como no logueado (conserva el username)
    // Si no esta activa, limpia el datastore
    fun logout() {
        viewModelScope.launch {
            val biometrics = dataStoreManager.biometricsFlow.first()
            if (biometrics) {
                dataStoreManager.logout()
            } else {
                dataStoreManager.clearSession()
            }
        }
    }

    fun setBiometrics(active: Boolean) {
        viewModelScope.launch {
            dataStoreManager.activeBiometrics(active)
        }
    }

    class Factory(private val dataStoreManager: DataStoreManager) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LoginViewModel(dataStoreManager) as T
        }
    }
}

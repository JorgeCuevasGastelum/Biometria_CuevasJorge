package cuevas.jorge.biometrics_cuevasjorge.viewmodels

import androidx.lifecycle.ViewModel
import cuevas.jorge.biometrics_cuevasjorge.datastore.DataStoreManager

class LoginViewModel(private val dataStoreManager: DataStoreManager): ViewModel() {
    private val emailCredential = "correo@gmail.com"
    private val passwordCredential = "abc1234"

    fun login(email: String, password: String){
        if(email.lowercase() == emailCredential && password == passwordCredential){

        }
    }
}
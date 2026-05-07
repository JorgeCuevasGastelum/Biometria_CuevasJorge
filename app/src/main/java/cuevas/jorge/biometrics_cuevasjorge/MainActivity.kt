package cuevas.jorge.biometrics_cuevasjorge

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import cuevas.jorge.biometrics_cuevasjorge.datastore.DataStoreManager
import cuevas.jorge.biometrics_cuevasjorge.screens.HomeScreen
import cuevas.jorge.biometrics_cuevasjorge.screens.LoginScreen
import cuevas.jorge.biometrics_cuevasjorge.ui.theme.Biometrics_CuevasJorgeTheme
import cuevas.jorge.biometrics_cuevasjorge.viewmodels.LoginViewModel

class MainActivity : AppCompatActivity() {
    private val dataStoreManager by lazy { DataStoreManager(this) }
    private val viewModel: LoginViewModel by viewModels { LoginViewModel.Factory(dataStoreManager) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Biometrics_CuevasJorgeTheme {
                val isLoggedIn by viewModel.isLoggedIn.collectAsState(initial = false)

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (isLoggedIn) {
                        HomeScreen(innerPadding, viewModel)
                    } else {
                        LoginScreen(innerPadding, this, viewModel)
                    }
                }
            }
        }
    }
}

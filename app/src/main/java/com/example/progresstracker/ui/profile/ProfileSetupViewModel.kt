package com.example.progresstracker.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.progresstracker.domain.repository.UserRepository
import com.example.progresstracker.domain.usecases.CalculateAndSaveProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileSetupViewModel @Inject constructor(
    // Inyectamos el Caso de Uso
    private val calculateAndSaveProfileUseCase: CalculateAndSaveProfileUseCase, 
    // Inyectamos el Repositorio para observar el perfil después de guardarlo
    private val userRepository: UserRepository 
) : ViewModel() {

    // Estado para la UI (usando StateFlow para observar cambios)
    private val _uiState = MutableStateFlow<ProfileSetupState>(ProfileSetupState.Loading)
    val uiState: StateFlow<ProfileSetupState> = _uiState

    // Función que la UI (Activity/Composable) llamará al presionar 'Guardar'
    fun saveProfile(
        nombre: String,
        peso: Double, 
        altura: Double,
        edad: Int,
        genero: Boolean, 
        activityLevel: Double,
        unidadPeso: String,
        unidadDistancia: String
    ) {
        viewModelScope.launch {
            // Manejo de la conversión: Si el peso está en libras, convertirlo a KG para el Dominio
            val pesoKg = if (unidadPeso == "lb") peso * 0.453592 else peso 
            
            // 1. Notificar a la UI que estamos guardando
            _uiState.value = ProfileSetupState.Saving

            try {
                // 2. Ejecutar el Caso de Uso
                calculateAndSaveProfileUseCase.execute(
                    nombre, pesoKg, altura, edad, genero, activityLevel, unidadPeso, unidadDistancia
                )
                
                // 3. Éxito
                _uiState.value = ProfileSetupState.Success("Perfil guardado con éxito.")
            } catch (e: Exception) {
                // 4. Error
                _uiState.value = ProfileSetupState.Error("Error al guardar el perfil: ${e.message}")
            }
        }
    }

    // Sellado de la clase para definir los posibles estados de la UI
    sealed class ProfileSetupState {
        object Loading : ProfileSetupState()
        object Saving : ProfileSetupState()
        data class Success(val message: String) : ProfileSetupState()
        data class Error(val message: String) : ProfileSetupState()
    }
}

package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.AuthConfig
import com.example.data.PhoneBrand
import com.example.data.PhoneCatalog
import com.example.data.PhoneDevice
import com.example.data.Playstyle
import com.example.data.RamOption
import com.example.data.SensitivityEngine
import com.example.data.SensitivityResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MainUiState(
    val isLoggedIn: Boolean = false,
    val loginUsername: String = "",
    val loginPassword: String = "",
    val loginError: Boolean = false,
    val searchQuery: String = "",
    val selectedBrandFilter: PhoneBrand? = null,
    val selectedDevice: PhoneDevice? = null,
    val customPhoneName: String = "",
    val selectedRam: RamOption? = null,
    val selectedPlaystyle: Playstyle = Playstyle.BALANCED,
    val filteredDevices: List<PhoneDevice> = PhoneCatalog.devices,
    val result: SensitivityResult? = null,
    val copyFeedbackActive: Boolean = false,
) {
    val activeStep: Int
        get() = when {
            selectedDevice == null -> 1
            selectedRam == null -> 2
            else -> 3
        }
}

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun onLoginUsernameChanged(username: String) {
        _uiState.update { state ->
            state.copy(loginUsername = username, loginError = false)
        }
    }

    fun onLoginPasswordChanged(password: String) {
        _uiState.update { state ->
            state.copy(loginPassword = password, loginError = false)
        }
    }

    fun onLoginSubmit(): Boolean {
        val current = _uiState.value
        val valid = AuthConfig.validate(current.loginUsername, current.loginPassword)
        if (valid) {
            _uiState.update { state ->
                state.copy(
                    isLoggedIn = true,
                    loginError = false,
                    loginPassword = "",
                )
            }
        } else {
            _uiState.update { state ->
                state.copy(loginError = true)
            }
        }
        return valid
    }

    fun onLogout() {
        _uiState.value = MainUiState()
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredDevices = filterDevices(query, state.selectedBrandFilter),
            )
        }
    }

    fun onBrandFilterSelected(brand: PhoneBrand?) {
        _uiState.update { state ->
            val newBrand = if (state.selectedBrandFilter == brand) null else brand
            state.copy(
                selectedBrandFilter = newBrand,
                filteredDevices = filterDevices(state.searchQuery, newBrand),
            )
        }
    }

    fun onDeviceSelected(device: PhoneDevice) {
        _uiState.update { state ->
            val updatedResult = state.selectedRam?.let { ram ->
                SensitivityEngine.calculate(device, state.customPhoneName, ram, state.selectedPlaystyle)
            }
            state.copy(
                selectedDevice = device,
                result = updatedResult,
                copyFeedbackActive = false,
            )
        }
    }

    fun onCustomPhoneNameChanged(name: String) {
        _uiState.update { state ->
            val updatedResult = if (state.selectedDevice != null && state.selectedRam != null) {
                SensitivityEngine.calculate(state.selectedDevice, name, state.selectedRam, state.selectedPlaystyle)
            } else {
                null
            }
            state.copy(
                customPhoneName = name,
                result = updatedResult,
                copyFeedbackActive = false,
            )
        }
    }

    fun onRamSelected(ram: RamOption) {
        _uiState.update { state ->
            val device = state.selectedDevice ?: return@update state
            val result = SensitivityEngine.calculate(device, state.customPhoneName, ram, state.selectedPlaystyle)
            state.copy(
                selectedRam = ram,
                result = result,
                copyFeedbackActive = false,
            )
        }
    }

    fun onPlaystyleSelected(playstyle: Playstyle) {
        _uiState.update { state ->
            val device = state.selectedDevice ?: return@update state.copy(selectedPlaystyle = playstyle)
            val ram = state.selectedRam ?: return@update state.copy(selectedPlaystyle = playstyle)
            val result = SensitivityEngine.calculate(device, state.customPhoneName, ram, playstyle)
            state.copy(
                selectedPlaystyle = playstyle,
                result = result,
                copyFeedbackActive = false,
            )
        }
    }

    fun onChangeDevice() {
        _uiState.update { state ->
            state.copy(
                selectedDevice = null,
                selectedRam = null,
                result = null,
                copyFeedbackActive = false,
            )
        }
    }

    fun onResetAll() {
        _uiState.update { state ->
            MainUiState(
                isLoggedIn = state.isLoggedIn,
                loginUsername = state.loginUsername,
            )
        }
    }

    fun onBackStep() {
        _uiState.update { state ->
            when {
                state.selectedRam != null -> state.copy(
                    selectedRam = null,
                    result = null,
                    copyFeedbackActive = false,
                )
                state.selectedDevice != null -> state.copy(
                    selectedDevice = null,
                    copyFeedbackActive = false,
                )
                else -> state
            }
        }
    }

    fun setCopyFeedbackActive(active: Boolean) {
        _uiState.update { it.copy(copyFeedbackActive = active) }
    }

    private fun filterDevices(query: String, brand: PhoneBrand?): List<PhoneDevice> {
        val trimmed = query.trim().lowercase()
        val matches = PhoneCatalog.devices.filter { device ->
            val brandMatches = brand == null || device.brand == brand
            val queryMatches = trimmed.isEmpty() ||
                device.model.lowercase().contains(trimmed) ||
                device.brand.displayName.lowercase().contains(trimmed) ||
                device.brand.shortLabel.lowercase().contains(trimmed) ||
                device.displaySpec.lowercase().contains(trimmed)
            brandMatches && queryMatches
        }

        // Always keep "Other / Custom Phone" easy to reach when searching unless specifically filtering another brand
        return if (brand == null && trimmed.isNotEmpty() && matches.none { it.isCustom }) {
            matches
        } else {
            matches
        }
    }
}

package com.josetoanto.myapplication.features.Parfums.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.josetoanto.myapplication.features.Parfums.domain.entities.Parfum
import com.josetoanto.myapplication.features.Parfums.domain.usecase.CreateParfumUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.DeleteParfumUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.GetParfumsUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.PutParfumUseCase
import com.josetoanto.myapplication.features.Parfums.presentation.screens.ObjectUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ParfumsViewModel(
    private val getParfumsUseCase: GetParfumsUseCase,
    private val createParfumUseCase: CreateParfumUseCase,
    private val putParfumUseCase: PutParfumUseCase,
    private val deleteParfumUseCase: DeleteParfumUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ObjectUiState())
    val uiState: StateFlow<ObjectUiState> = _uiState.asStateFlow()

    fun loadParfums(token: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            val result = getParfumsUseCase(token)
            result.fold(
                onSuccess = { list ->
                    _uiState.value = _uiState.value.copy(isLoading = false, parfums = list)
                },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Error al cargar perfumes"
                    )
                }
            )
        }
    }

    fun selectParfumForEdit(parfum: Parfum) {
        _uiState.value = _uiState.value.copy(
            selectedParfum = parfum,
            formName = parfum.name,
            formBrand = parfum.brand,
            formDescription = parfum.description,
            formStock = parfum.stock.toString(),
            formPrice = parfum.price.toString(),
            formError = null
        )
    }

    fun clearForm() {
        _uiState.value = _uiState.value.copy(
            selectedParfum = null,
            formName = "",
            formBrand = "",
            formDescription = "",
            formStock = "",
            formPrice = "",
            formError = null
        )
    }

    fun onFormNameChanged(value: String) { _uiState.value = _uiState.value.copy(formName = value) }
    fun onFormBrandChanged(value: String) { _uiState.value = _uiState.value.copy(formBrand = value) }
    fun onFormDescriptionChanged(value: String) { _uiState.value = _uiState.value.copy(formDescription = value) }
    fun onFormStockChanged(value: String) { _uiState.value = _uiState.value.copy(formStock = value) }
    fun onFormPriceChanged(value: String) { _uiState.value = _uiState.value.copy(formPrice = value) }

    fun createParfum(token: String, onSuccess: () -> Unit) {
        val state = _uiState.value
        val stock = state.formStock.toIntOrNull()
        val price = state.formPrice.toDoubleOrNull()
        if (state.formName.isBlank() || state.formBrand.isBlank() || stock == null || price == null) {
            _uiState.value = state.copy(formError = "Por favor completa todos los campos correctamente")
            return
        }
        val parfum = Parfum(name = state.formName, brand = state.formBrand,
            description = state.formDescription, stock = stock, price = price)
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isFormLoading = true, formError = null)
            val result = createParfumUseCase(token, parfum)
            result.fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(isFormLoading = false)
                    loadParfums(token)
                    onSuccess()
                },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isFormLoading = false,
                        formError = e.message ?: "Error al crear perfume"
                    )
                }
            )
        }
    }

    fun updateParfum(token: String, onSuccess: () -> Unit) {
        val state = _uiState.value
        val id = state.selectedParfum?.id ?: return
        val stock = state.formStock.toIntOrNull()
        val price = state.formPrice.toDoubleOrNull()
        if (state.formName.isBlank() || state.formBrand.isBlank() || stock == null || price == null) {
            _uiState.value = state.copy(formError = "Por favor completa todos los campos correctamente")
            return
        }
        val parfum = Parfum(id = id, name = state.formName, brand = state.formBrand,
            description = state.formDescription, stock = stock, price = price)
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isFormLoading = true, formError = null)
            val result = putParfumUseCase(token, id, parfum)
            result.fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(isFormLoading = false)
                    loadParfums(token)
                    onSuccess()
                },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isFormLoading = false,
                        formError = e.message ?: "Error al actualizar perfume"
                    )
                }
            )
        }
    }

    fun deleteParfum(token: String, id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val result = deleteParfumUseCase(token, id)
            result.fold(
                onSuccess = { loadParfums(token) },
                onFailure = { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Error al eliminar perfume"
                    )
                }
            )
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

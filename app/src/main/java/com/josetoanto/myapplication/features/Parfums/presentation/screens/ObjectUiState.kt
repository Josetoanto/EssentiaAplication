package com.josetoanto.myapplication.features.Parfums.presentation.screens

import com.josetoanto.myapplication.features.Parfums.domain.entities.Parfum

data class ObjectUiState(
    val parfums: List<Parfum> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false,
    val successMessage: String? = null,
    // For create/edit form
    val selectedParfum: Parfum? = null,
    val formName: String = "",
    val formBrand: String = "",
    val formDescription: String = "",
    val formStock: String = "",
    val formPrice: String = "",
    val isFormLoading: Boolean = false,
    val formError: String? = null
)

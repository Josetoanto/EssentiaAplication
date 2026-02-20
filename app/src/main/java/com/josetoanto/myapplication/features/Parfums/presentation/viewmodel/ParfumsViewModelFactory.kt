package com.josetoanto.myapplication.features.Parfums.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.josetoanto.myapplication.features.Parfums.domain.usecase.CreateParfumUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.DeleteParfumUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.GetParfumsUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.PutParfumUseCase

class ParfumsViewModelFactory(
    private val getParfumsUseCase: GetParfumsUseCase,
    private val createParfumUseCase: CreateParfumUseCase,
    private val putParfumUseCase: PutParfumUseCase,
    private val deleteParfumUseCase: DeleteParfumUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ParfumsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ParfumsViewModel(
                getParfumsUseCase,
                createParfumUseCase,
                putParfumUseCase,
                deleteParfumUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

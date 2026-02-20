package com.josetoanto.myapplication.core.di

import android.content.Context
import com.josetoanto.myapplication.BuildConfig
import com.josetoanto.myapplication.core.network.AuthApi
import com.josetoanto.myapplication.core.network.ParfumsApi
import com.josetoanto.myapplication.features.Parfums.data.datasource.ParfumsRemoteDataSource
import com.josetoanto.myapplication.features.Parfums.data.repository.ParfumRepositoryImpl
import com.josetoanto.myapplication.features.Parfums.domain.repositories.ParfumsRepository
import com.josetoanto.myapplication.features.Parfums.domain.usecase.CreateParfumUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.DeleteParfumUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.GetParfumsUseCase
import com.josetoanto.myapplication.features.Parfums.domain.usecase.PutParfumUseCase
import com.josetoanto.myapplication.features.auth.data.datasource.AuthRemoteDataSource
import com.josetoanto.myapplication.features.auth.data.local.AuthTokenDataStoreImpl
import com.josetoanto.myapplication.features.auth.data.repository.AuthRepositoryImpl
import com.josetoanto.myapplication.features.auth.domain.repositories.AuthRepository
import com.josetoanto.myapplication.features.auth.domain.usecase.LoginUseCase
import com.josetoanto.myapplication.features.auth.domain.usecase.RegisterUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val authApi: AuthApi = retrofit.create(AuthApi::class.java)
    private val parfumsApi: ParfumsApi = retrofit.create(ParfumsApi::class.java)

    val tokenDataStore = AuthTokenDataStoreImpl(context)

    // Auth
    private val authRemoteDataSource = AuthRemoteDataSource(authApi)
    private val authRepository: AuthRepository = AuthRepositoryImpl(authRemoteDataSource, tokenDataStore)
    val loginUseCase = LoginUseCase(authRepository)
    val registerUseCase = RegisterUseCase(authRepository)

    // Parfums
    private val parfumsRemoteDataSource = ParfumsRemoteDataSource(parfumsApi)
    private val parfumsRepository: ParfumsRepository = ParfumRepositoryImpl(parfumsRemoteDataSource)
    val getParfumsUseCase = GetParfumsUseCase(parfumsRepository)
    val createParfumUseCase = CreateParfumUseCase(parfumsRepository)
    val putParfumUseCase = PutParfumUseCase(parfumsRepository)
    val deleteParfumUseCase = DeleteParfumUseCase(parfumsRepository)
}

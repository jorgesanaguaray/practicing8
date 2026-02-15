package com.jorge.practicing8.authentication.data.di

import com.jorge.practicing8.authentication.data.repository.LoginRepositoryImpl
import com.jorge.practicing8.authentication.domain.repository.LoginRepository
import com.jorge.practicing8.authentication.domain.usecases.SaveUsernameAndPasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidateUsernameUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthenticationModule {

    @Provides
    @Singleton
    fun provideLoginRepository(): LoginRepository {
        return LoginRepositoryImpl()
    }

    @Provides
    @Singleton
    fun provideValidateUsernameUseCase(): ValidateUsernameUseCase {
        return ValidateUsernameUseCase()
    }

    @Provides
    @Singleton
    fun provideValidatePasswordUseCase(): ValidatePasswordUseCase {
        return ValidatePasswordUseCase()
    }

    @Provides
    @Singleton
    fun provideSaveUsernameAndPasswordUseCase(repository: LoginRepository): SaveUsernameAndPasswordUseCase {
        return SaveUsernameAndPasswordUseCase(repository)
    }

}
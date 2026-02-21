package com.jorge.practicing8.authentication.data.di

import com.jorge.practicing8.authentication.data.matcher.EmailMatcherImpl
import com.jorge.practicing8.authentication.data.repository.AuthenticationRepositoryImpl
import com.jorge.practicing8.authentication.domain.matcher.EmailMatcher
import com.jorge.practicing8.authentication.domain.repository.AuthenticationRepository
import com.jorge.practicing8.authentication.domain.usecases.GetUserIdUseCase
import com.jorge.practicing8.authentication.domain.usecases.LoginUseCase
import com.jorge.practicing8.authentication.domain.usecases.RegisterUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidateEmailUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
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
    fun provideAuthenticationRepository(): AuthenticationRepository {
        return AuthenticationRepositoryImpl()
    }

    @Provides
    @Singleton
    fun provideEmailMatcher(): EmailMatcher {
        return EmailMatcherImpl()
    }

    @Provides
    @Singleton
    fun provideValidateEmailUseCase(emailMatcher: EmailMatcher): ValidateEmailUseCase {
        return ValidateEmailUseCase(emailMatcher)
    }

    @Provides
    @Singleton
    fun provideValidatePasswordUseCase(): ValidatePasswordUseCase {
        return ValidatePasswordUseCase()
    }

    @Provides
    @Singleton
    fun provideLoginUseCase(repository: AuthenticationRepository): LoginUseCase {
        return LoginUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideRegisterUseCase(repository: AuthenticationRepository): RegisterUseCase {
        return RegisterUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetUserIdUseCase(repository: AuthenticationRepository): GetUserIdUseCase {
        return GetUserIdUseCase(repository)
    }

}
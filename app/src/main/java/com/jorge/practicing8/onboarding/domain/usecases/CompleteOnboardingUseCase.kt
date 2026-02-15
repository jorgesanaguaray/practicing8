package com.jorge.practicing8.onboarding.domain.usecases

import com.jorge.practicing8.onboarding.domain.repository.OnboardingRepository

class CompleteOnboardingUseCase(
    private val repository: OnboardingRepository
) {

    operator fun invoke() {
        repository.completeOnboarding()
    }

}
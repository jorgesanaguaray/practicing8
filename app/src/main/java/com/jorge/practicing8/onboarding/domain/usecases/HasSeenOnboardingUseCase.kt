package com.jorge.practicing8.onboarding.domain.usecases

import com.jorge.practicing8.onboarding.domain.repository.OnboardingRepository

class HasSeenOnboardingUseCase(
    private val repository: OnboardingRepository
) {

    operator fun invoke(): Boolean {
        return repository.hasSeenOnboarding()
    }

}
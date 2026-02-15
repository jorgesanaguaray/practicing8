package com.jorge.practicing8.onboarding.domain.repository

interface OnboardingRepository {

    fun hasSeenOnboarding(): Boolean
    fun completeOnboarding()

}
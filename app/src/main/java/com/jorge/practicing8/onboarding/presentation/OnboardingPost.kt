package com.jorge.practicing8.onboarding.presentation

import androidx.annotation.DrawableRes

data class OnboardingPost(

    val title: String,
    val description: String,
    @DrawableRes val image: Int

)
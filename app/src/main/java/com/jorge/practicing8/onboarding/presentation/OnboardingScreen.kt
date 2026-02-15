package com.jorge.practicing8.onboarding.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.jorge.practicing8.R
import com.jorge.practicing8.onboarding.presentation.components.OnboardingPager

@Composable
fun OnboardingScreen(
    modifier: Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
    onFinish: () -> Unit
) {

    LaunchedEffect(viewModel.hasSeenOnboarding) {
        if (viewModel.hasSeenOnboarding) {
            onFinish()
        }
    }

    val posts = listOf(
        OnboardingPost(title = "Title 1", description = "Description 1", image = R.drawable.ic_launcher_background),
        OnboardingPost(title = "Title 2", description = "Description 2", image = R.drawable.ic_launcher_background),
        OnboardingPost(title = "Title 3", description = "Description 3", image = R.drawable.ic_launcher_background),
        OnboardingPost(title = "Title 4", description = "Description 4", image = R.drawable.ic_launcher_background)
    )

    OnboardingPager(
        modifier = modifier,
        posts = posts,
        onFinish = {
            viewModel.completeOnboarding()
            onFinish()
        }
    )

}
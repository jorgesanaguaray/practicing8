package com.jorge.practicing8.onboarding.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.rememberPagerState
import com.jorge.practicing8.onboarding.presentation.OnboardingPost
import kotlinx.coroutines.launch

@Composable
fun OnboardingPager(
    modifier: Modifier,
    posts: List<OnboardingPost>,
    onFinish: () -> Unit
) {

    val pagerState = rememberPagerState()
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        HorizontalPager(count = posts.size, state = pagerState) { index ->

            val post = posts[index]

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Text(text = post.title)
                Image(painter = painterResource(post.image), contentDescription = "")
                Text(text = post.description)

            }

        }

        if (pagerState.currentPage == posts.lastIndex) {

            Button(onClick = onFinish) {
                Text(text = "Get Started")
            }

        } else {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextButton(onClick = onFinish) {
                    Text(text = "Skip")
                }

                HorizontalPagerIndicator(pagerState = pagerState)

                TextButton(onClick = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                }) {
                    Text(text = "Next")
                }

            }

        }

    }

}
package com.jorge.practicing8.authentication.data.matcher

import android.util.Patterns
import com.jorge.practicing8.authentication.domain.matcher.EmailMatcher

class EmailMatcherImpl: EmailMatcher {

    override fun validateEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

}
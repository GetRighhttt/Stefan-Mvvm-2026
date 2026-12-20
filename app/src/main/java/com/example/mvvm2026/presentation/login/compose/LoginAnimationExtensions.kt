package com.example.mvvm2026.presentation.login.compose

import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically

internal fun accountNoticeExit(): ExitTransition = shrinkVertically() + fadeOut()

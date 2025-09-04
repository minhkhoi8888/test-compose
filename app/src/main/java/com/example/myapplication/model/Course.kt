package com.example.myapplication.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Course(
    @StringRes val stringResource: Int,
    val availableCourse: Int,
    @DrawableRes val imageResource: Int,
)

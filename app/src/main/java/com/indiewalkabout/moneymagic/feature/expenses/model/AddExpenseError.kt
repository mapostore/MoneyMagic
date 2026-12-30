package com.indiewalkabout.moneymagic.feature.expenses.model

enum class AddExpenseError {
    EnterAmount,
    AmountMustBePositive,
    MissingCategory,
    InvalidAmount,
    InvalidDateTime,
    SaveFailed,
}

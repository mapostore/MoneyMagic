package com.indiewalkabout.moneymagic.feature.expenses.model

enum class ExpenseDetailError {
    EnterAmount,
    AmountMustBePositive,
    MissingCategory,
    InvalidAmount,
    InvalidDateTime,
    SaveFailed,
    DeleteFailed,
}

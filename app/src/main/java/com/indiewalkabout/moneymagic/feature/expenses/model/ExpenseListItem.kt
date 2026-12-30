package com.indiewalkabout.moneymagic.feature.expenses.model

import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Expense

data class ExpenseListItem(
    val expense: Expense,
    val categoryName: String,
    val paymentMethodName: String?,
)

package com.indiewalkabout.moneymagic.feature.expenses.model

data class ExpenseDraftInput(
    val name: String? = null,
    val amount: String? = null,
    val date: String? = null,
    val merchant: String? = null,
    val description: String? = null,
    val notes: String? = null,
)

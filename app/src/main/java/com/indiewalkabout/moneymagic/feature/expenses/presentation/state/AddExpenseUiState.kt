package com.indiewalkabout.moneymagic.feature.expenses.presentation.state

import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Category
import com.indiewalkabout.moneymagic.feature.expenses.domain.model.PaymentMethod
import com.indiewalkabout.moneymagic.feature.expenses.model.AddExpenseError

data class AddExpenseUiState(
    val name: String = "",
    val amount: String = "",
    val categoryId: Long? = null,
    val paymentMethodId: Long? = null,
    val date: String = "",
    val time: String = "",
    val merchant: String = "",
    val description: String = "",
    val notes: String = "",
    val categories: List<Category> = emptyList(),
    val paymentMethods: List<PaymentMethod> = emptyList(),
    val canSave: Boolean = false,
    val errorMessage: AddExpenseError? = null,
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
)

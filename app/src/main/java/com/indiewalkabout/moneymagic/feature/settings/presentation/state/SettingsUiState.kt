package com.indiewalkabout.moneymagic.feature.settings.presentation.state

import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Category
import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Expense
import com.indiewalkabout.moneymagic.feature.expenses.domain.model.PaymentMethod
import com.indiewalkabout.moneymagic.feature.expenses.domain.model.PaymentMethodType

data class SettingsUiState(
    val categories: List<Category> = emptyList(),
    val paymentMethods: List<PaymentMethod> = emptyList(),
    val expenses: List<Expense> = emptyList(),
    val categoryName: String = "",
    val editingCategoryId: Long? = null,
    val paymentMethodName: String = "",
    val paymentMethodType: PaymentMethodType = PaymentMethodType.Card,
    val editingPaymentMethodId: Long? = null,
    val showDeleteAllConfirmation: Boolean = false,
    val deleteAllConfirmationText: String = "",
    val isDeletingAllExpenses: Boolean = false,
    val deleteAllExpensesFailed: Boolean = false,
) {
    val canDeleteAllExpenses: Boolean
        get() = deleteAllConfirmationText.trim() == "yes" && !isDeletingAllExpenses
}

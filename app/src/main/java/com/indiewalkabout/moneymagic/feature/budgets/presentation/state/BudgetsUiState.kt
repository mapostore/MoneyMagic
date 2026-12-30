package com.indiewalkabout.moneymagic.feature.budgets.presentation.state

import com.indiewalkabout.moneymagic.feature.budgets.domain.model.BudgetProgress
import com.indiewalkabout.moneymagic.feature.budgets.model.BudgetError
import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Category

data class BudgetsUiState(
    val name: String = "",
    val amount: String = "",
    val thresholdPercent: String = "80",
    val selectedCategoryId: Long? = null,
    val categories: List<Category> = emptyList(),
    val budgetProgress: List<BudgetProgress> = emptyList(),
    val canSave: Boolean = false,
    val errorMessage: BudgetError? = null,
    val isSaving: Boolean = false,
)

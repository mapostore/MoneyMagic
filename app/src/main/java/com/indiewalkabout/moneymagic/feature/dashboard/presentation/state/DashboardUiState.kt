package com.indiewalkabout.moneymagic.feature.dashboard.presentation.state

import com.indiewalkabout.moneymagic.feature.budgets.domain.model.BudgetProgress
import com.indiewalkabout.moneymagic.feature.dashboard.model.CategorySpend
import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Expense

data class DashboardUiState(
    val recentExpenses: List<Expense> = emptyList(),
    val budgetProgress: List<BudgetProgress> = emptyList(),
    val topCategories: List<CategorySpend> = emptyList(),
)

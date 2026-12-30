package com.indiewalkabout.moneymagic.feature.expenses.presentation.state

import com.indiewalkabout.moneymagic.feature.expenses.model.ExpenseListItem
import com.indiewalkabout.moneymagic.feature.expenses.model.ExpensePeriodFilter
import com.indiewalkabout.moneymagic.feature.expenses.model.ExpenseSortOption

data class ExpensesUiState(
    val expenses: List<ExpenseListItem> = emptyList(),
    val selectedPeriodFilter: ExpensePeriodFilter = ExpensePeriodFilter.ALL,
    val selectedSortOption: ExpenseSortOption = ExpenseSortOption.NEWEST,
)

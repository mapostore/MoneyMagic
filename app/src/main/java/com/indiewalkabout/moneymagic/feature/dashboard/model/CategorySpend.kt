package com.indiewalkabout.moneymagic.feature.dashboard.model

import com.indiewalkabout.moneymagic.feature.expenses.domain.model.Category

data class CategorySpend(
    val category: Category,
    val amountMinor: Long,
)

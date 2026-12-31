package com.own.myexpensetracker.interfaces

enum class DateFilters(
    val label: String,
) {
    ALL("All"),
    TODAY("Today"),
    YESTERDAY("Yesterday"),
    THIS_MONTH("This Month"),
}
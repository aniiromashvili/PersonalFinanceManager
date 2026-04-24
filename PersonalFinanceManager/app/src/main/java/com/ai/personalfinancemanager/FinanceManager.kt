package com.ai.personalfinancemanager

class FinanceManager {

    // Unique formula: letters in "Iromashvili" (11) + birth month (10) = 21%
    private val savingsPercent: Double = 21.0

    fun calculateTotalExpenses(model: FinanceModel): Double {
        return model.rent + model.meals
    }

    fun calculateSavings(model: FinanceModel): Double {
        return model.salary * (savingsPercent / 100.0)
    }

    fun calculateRemainingBalance(model: FinanceModel): Double {
        val totalExpenses = calculateTotalExpenses(model)
        val savings = calculateSavings(model)
        return model.salary - totalExpenses - savings
    }

    fun isSalaryEnough(model: FinanceModel): Boolean {
        return model.salary >= calculateTotalExpenses(model)
    }

    fun getSavingsPercent(): Double = savingsPercent
}

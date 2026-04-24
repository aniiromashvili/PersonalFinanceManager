package com.ai.personalfinancemanager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.ai_fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val salary = arguments?.getDouble("salary") ?: 0.0
        val rent = arguments?.getDouble("rent") ?: 0.0
        val meals = arguments?.getDouble("meals") ?: 0.0

        val model = FinanceModel(salary, rent, meals)
        val manager = FinanceManager()

        val totalExpenses = manager.calculateTotalExpenses(model)
        val savings = manager.calculateSavings(model)
        val remaining = manager.calculateRemainingBalance(model)
        val isEnough = manager.isSalaryEnough(model)
        val savingsPercent = manager.getSavingsPercent()

        val tvSalary = view.findViewById<TextView>(R.id.ai_tv_salary_value)
        val tvRent = view.findViewById<TextView>(R.id.ai_tv_rent_value)
        val tvMeals = view.findViewById<TextView>(R.id.ai_tv_meals_value)
        val tvTotalExpenses = view.findViewById<TextView>(R.id.ai_tv_total_expenses_value)
        val tvSavings = view.findViewById<TextView>(R.id.ai_tv_savings_value)
        val tvRemaining = view.findViewById<TextView>(R.id.ai_tv_remaining_value)
        val tvStatus = view.findViewById<TextView>(R.id.ai_tv_status)
        val tvIdentity = view.findViewById<TextView>(R.id.ai_tv_identity)
        val tvSavingsPercent = view.findViewById<TextView>(R.id.ai_tv_savings_percent)

        tvSalary.text = "₾ %.2f".format(salary)
        tvRent.text = "₾ %.2f".format(rent)
        tvMeals.text = "₾ %.2f".format(meals)
        tvTotalExpenses.text = "₾ %.2f".format(totalExpenses)
        tvSavings.text = "₾ %.2f".format(savings)
        tvRemaining.text = "₾ %.2f".format(remaining)
        tvSavingsPercent.text = "Savings Rate: ${savingsPercent.toInt()}% (letters in Iromashvili: 11 + birth month: 10)"

        // Dynamic identity — hardcoded from Kotlin as required
        val firstName = "Ani"
        val lastName = "Iromashvili"
        val yearOfBirth = 2005
        tvIdentity.text = "$firstName $lastName · $yearOfBirth"

        // Visual validation: red if salary < expenses, green otherwise
        val color = if (isEnough) {
            ContextCompat.getColor(requireContext(), R.color.ai_color_success)
        } else {
            ContextCompat.getColor(requireContext(), R.color.ai_color_error)
        }

        tvStatus.setTextColor(color)
        tvSalary.setTextColor(color)
        tvRent.setTextColor(color)
        tvMeals.setTextColor(color)
        tvTotalExpenses.setTextColor(color)
        tvSavings.setTextColor(color)
        tvRemaining.setTextColor(color)

        if (isEnough) {
            tvStatus.text = "✓ Your salary covers all expenses"
        } else {
            tvStatus.text = "✗ Warning: Expenses exceed your salary!"
        }
    }
}

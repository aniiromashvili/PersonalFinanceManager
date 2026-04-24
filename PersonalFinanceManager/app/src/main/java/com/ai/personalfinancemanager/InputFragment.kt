package com.ai.personalfinancemanager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.core.os.bundleOf
import androidx.fragment.app.commit

class InputFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.ai_fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editSalary = view.findViewById<EditText>(R.id.ai_edit_salary)
        val editRent = view.findViewById<EditText>(R.id.ai_edit_rent)
        val editMeals = view.findViewById<EditText>(R.id.ai_edit_meals)
        val btnCalculate = view.findViewById<Button>(R.id.ai_btn_calculate)

        btnCalculate.setOnClickListener {
            val salaryText = editSalary.text.toString().trim()
            val rentText = editRent.text.toString().trim()
            val mealsText = editMeals.text.toString().trim()

            if (salaryText.isEmpty() || rentText.isEmpty() || mealsText.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val salary = salaryText.toDoubleOrNull()
            val rent = rentText.toDoubleOrNull()
            val meals = mealsText.toDoubleOrNull()

            if (salary == null || rent == null || meals == null) {
                Toast.makeText(requireContext(), "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bundle = bundleOf(
                "salary" to salary,
                "rent" to rent,
                "meals" to meals
            )

            val resultFragment = ResultFragment()
            resultFragment.arguments = bundle

            parentFragmentManager.commit {
                setCustomAnimations(
                    android.R.anim.slide_in_left,
                    android.R.anim.slide_out_right,
                    android.R.anim.slide_in_left,
                    android.R.anim.slide_out_right
                )
                replace(R.id.ai_input_fragment_container, resultFragment)
                addToBackStack(null)
            }
        }
    }
}

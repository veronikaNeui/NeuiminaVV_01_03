package com.bignerdranch.android.neuiminavv_01_03

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class CalcFragment : Fragment(R.layout.cost_calculation) {

    // Базовая стоимость 1 кв. метра (в тыс. рублей)
    private val pricePerMeter = 100.0

    /**
     * Инициализирует элементы экрана расчета стоимости и назначает обработчики событий.
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvBack = view.findViewById<View>(R.id.tvBackToMenu)
        val spinner = view.findViewById<Spinner>(R.id.spinnerFlatType)
        val etMeters = view.findViewById<EditText>(R.id.etMeters)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)
        val tvResultPreview = view.findViewById<TextView>(R.id.tvResultPreview)

        // Возврат на экран регистрации по нажатию на стрелку
        tvBack.setOnClickListener {
            (activity as? MainActivity)?.openFragment(LoginFragment())
        }

        // Расчет стоимости по нажатию на кнопку «РАССЧИТАТЬ»
        btnCalculate.setOnClickListener {
            val metersText = etMeters.text.toString()
            if (metersText.trim().isEmpty()) {
                Toast.makeText(requireContext(), "Введите количество метров", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val meters = metersText.toDoubleOrNull() ?: 0.0
            val totalCost = calculateCost(spinner.selectedItemPosition, meters)
            val formattedResult = String.format("%.1f тыс. руб.", totalCost)

            tvResultPreview.text = formattedResult
            showResultDialog(meters, formattedResult)
        }
    }

    /**
     * Вычисляет стоимость квартиры в тыс. рублей по формулам из задания:
     * 0: 1-о комнатная квартира = стоимость метра * количество метров * 1,4
     * 1: 2-х комнатная квартира = стоимость метра * количество метров
     * 2: 3-х комнатная квартира = стоимость метра * количество метров * 0,8
     * 3: Студия = стоимость метра * количество метров * 1,1
     */
    private fun calculateCost(typeIndex: Int, meters: Double): Double {
        val coefficient = when (typeIndex) {
            0 -> 1.4
            1 -> 1.0
            2 -> 0.8
            3 -> 1.1
            else -> 1.0
        }
        return pricePerMeter * meters * coefficient
    }

    /**
     * Выводит диалоговое окно с результатом расчета и передает данные на 3-й экран.
     */
    private fun showResultDialog(meters: Double, resultText: String) {
        AlertDialog.Builder(requireContext())
            .setTitle("Результат расчета")
            .setMessage("Стоимость квартиры: $resultText")
            .setPositiveButton("Далее") { _, _ ->
                val resultFragment = ResultFragment().apply {
                    arguments = Bundle().apply {
                        putDouble("meters", meters)
                        putString("result", resultText)
                    }
                }
                (activity as? MainActivity)?.openFragment(resultFragment)
            }
            .setNegativeButton("Закрыть", null)
            .show()
    }
}
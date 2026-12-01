package com.bignerdranch.android.neuiminavv_01_03

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment(R.layout.calculate) {

    // Получает переданные данные о метраже и итоговой стоимости и выводит их на экран
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvMeters = view.findViewById<TextView>(R.id.tvFinalMeters)
        val tvResult = view.findViewById<TextView>(R.id.tvFinalResult)
        val btnRegistration = view.findViewById<Button>(R.id.btnToRegistration)

        val meters = arguments?.getDouble("meters") ?: 0.0
        val result = arguments?.getString("result") ?: "0 тыс. руб."

        tvMeters.text = "$meters м^2"
        tvResult.text = result

        // Переход на экран регистрации по нажатию на кнопку
        btnRegistration.setOnClickListener {
            (activity as? MainActivity)?.openFragment(LoginFragment())
        }
    }
}
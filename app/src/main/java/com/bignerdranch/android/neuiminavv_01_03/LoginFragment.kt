package com.bignerdranch.android.neuiminavv_01_03

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class LoginFragment : Fragment(R.layout.flat_bank) {

    // Инициализирует поля ввода и кнопку входа, загружает сохраненные данные пользователя из SharedPreferences
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        loadUserData(etLogin, etPassword)

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString()
            val password = etPassword.text.toString()
            validateAndNavigate(login, password)
        }
    }

    // Загружает сохраненные логин и пароль из SharedPreferences и заполняет поля
    private fun loadUserData(etLogin: EditText, etPassword: EditText)
    {
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        etLogin.setText(sharedPref.getString("USER_LOGIN", ""))
        etPassword.setText(sharedPref.getString("USER_PASSWORD", ""))
    }

    // Сохраняет введенные логин и пароль пользователя в SharedPreferences
    private fun saveUserData(login: String, password: String)
    {
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        sharedPref.edit().putString("USER_LOGIN", login).putString("USER_PASSWORD", password).apply()
    }

    // Проверяет заполненность полей сохраняет данные и переходит на экран расчета
    private fun validateAndNavigate(login: String, password: String)
    {
        if (login.trim().isEmpty() || password.trim().isEmpty())
        {
            Toast.makeText(requireContext(), "Введите логин и пароль", Toast.LENGTH_SHORT).show()

        }
        else
        {
            saveUserData(login, password)
            (activity as? MainActivity)?.openFragment(CalcFragment())
        }
    }
}
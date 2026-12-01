package com.bignerdranch.android.neuiminavv_01_03

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    /**
     * Загружает первый экран (регистрацию) при старте приложения.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            openFragment(LoginFragment())
        }
    }

    /**
     * Заменяет текущий фрагмент в контейнере fragment_container на переданный.
     */
    fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
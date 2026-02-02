package com.example.islami

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.islami.fragments.hadeeth.HadeethFragment
import com.example.islami.fragments.quran.QuranFragment
import com.example.islami.fragments.radio.RadioFragment
import com.example.islami.fragments.sebha.SebhaFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initial()
        bottomNav.setOnItemSelectedListener {
            navbarselector(it)
        }

    }

    private fun navbarselector(it: MenuItem): Boolean {

        when(it.itemId){
            R.id.quranFragment->
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container,
                        QuranFragment())
                    .commit()
            R.id.hadeethFragment->
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container,
                        HadeethFragment())
                    .commit()
            R.id.sebhaFragment->
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container,
                        SebhaFragment()
                    )
                    .commit()
            else-> supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container,
                    RadioFragment())
                .commit()
        }
        return true
    }

    private fun initial() {
        bottomNav=findViewById(R.id.bottom_nav)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container,
                QuranFragment())
            .commit()
    }
}
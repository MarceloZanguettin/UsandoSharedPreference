package com.example.usandosharedpreference

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

private const val SP_NAME = "PREFERENCE_NAME"

class MainActivity : AppCompatActivity() {

    private lateinit var ivStar: ImageView

    var ligado = false

    private lateinit var sharedPreferences: SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        ivStar = findViewById(R.id.ivStar)
        sharedPreferences = getSharedPreferences(SP_NAME, MODE_PRIVATE)
        ligado = sharedPreferences.getBoolean("ligado", false)

        if ( ligado) {
            ivStar.setImageResource(android.R.drawable.star_big_off)
        } else {
            ivStar.setImageResource(android.R.drawable.star_big_on)
        }


    }

    fun btOnOffOnClick(view: View) {
        if ( ligado) {
            ivStar.setImageResource(android.R.drawable.star_big_off)
            ligado = false
        } else {
            ivStar.setImageResource(android.R.drawable.star_big_on)
            ligado = true
        }

        val editor = sharedPreferences.edit()
        editor.putBoolean("ligado", ligado)
        editor.commit()
    }

    fun btConfiguracoesOnClick(view: View) {
        val intent = Intent(this, SettingsActivity::class.java)
        startActivity(intent)
    }
}
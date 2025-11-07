package com.example.homework2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailsActivity : AppCompatActivity() {

    private lateinit var btnSizeS: TextView
    private lateinit var btnSizeM: TextView
    private lateinit var btnSizeL: TextView
    private lateinit var btnBuyNow: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.details_activity)

        val root: View = findViewById(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnSizeS = findViewById(R.id.btn_size_s)
        btnSizeM = findViewById(R.id.btn_size_m)
        btnSizeL = findViewById(R.id.btn_size_l)
        btnBuyNow = findViewById(R.id.btn_buy_now)

        updateSizeSelection(btnSizeM)

        btnSizeS.setOnClickListener { updateSizeSelection(btnSizeS) }
        btnSizeM.setOnClickListener { updateSizeSelection(btnSizeM) }
        btnSizeL.setOnClickListener { updateSizeSelection(btnSizeL) }

        btnBuyNow.setOnClickListener {
            val intent = Intent(this, OrderActivity::class.java)
            startActivity(intent)
        }
    }


    private fun updateSizeSelection(selectedButton: TextView) {

        val unselectedStyle = R.style.SizeButton
        val selectedStyle = R.style.SizeButton_Selected

        val unselectedDrawable = R.drawable.size_button_unselected
        val selectedDrawable = R.drawable.size_button_selected

        btnSizeS.setTextAppearance(unselectedStyle)
        btnSizeS.setBackgroundResource(unselectedDrawable)

        btnSizeM.setTextAppearance(unselectedStyle)
        btnSizeM.setBackgroundResource(unselectedDrawable)

        btnSizeL.setTextAppearance(unselectedStyle)
        btnSizeL.setBackgroundResource(unselectedDrawable)

        selectedButton.setTextAppearance(selectedStyle)
        selectedButton.setBackgroundResource(selectedDrawable)

    }
}
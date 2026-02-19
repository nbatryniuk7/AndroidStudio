package com.pr.firstproject

import android.accessibilityservice.GestureDescription
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class Product (
    val id: Int,
    val name: String,
    val shortDescription: String,
    val imageUrl: String
)
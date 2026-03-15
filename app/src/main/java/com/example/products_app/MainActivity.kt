package com.example.products_app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.products_app.all.AllProductsActivity
import com.example.products_app.fav.FavProductsActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(onClick = {startActivity(Intent(this@MainActivity, AllProductsActivity::class.java)) }) {
                    Text(text = "All Products")
                }
                Button(onClick = {startActivity(Intent(this@MainActivity, FavProductsActivity::class.java)) }) {
                    Text(text = "Favorite Products")
                }
                Button(onClick = {finish()}) {
                    Text(text = "Exit")
                }
            }
        }
    }
}


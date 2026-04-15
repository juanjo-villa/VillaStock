package com.villastock.villastock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.villastock.villastock.ui.navigation.NavGraph
import com.villastock.villastock.ui.theme.VillaStockTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            VillaStockTheme {

                NavGraph()

            }

        }
    }
}


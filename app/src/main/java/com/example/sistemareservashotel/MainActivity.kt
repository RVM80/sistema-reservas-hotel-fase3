package com.example.sistemareservashotel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.sistemareservashotel.ui.navigation.AppNavigation
import com.example.sistemareservashotel.ui.theme.SistemaReservasHotelTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            SistemaReservasHotelTheme {

                AppNavigation()

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {

    SistemaReservasHotelTheme {

        AppNavigation()

    }
}
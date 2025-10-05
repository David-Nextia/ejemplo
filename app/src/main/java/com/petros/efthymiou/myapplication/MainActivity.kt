package com.petros.efthymiou.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.petros.efthymiou.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(dynamicColor = false) {
                HolaMundoApp()
            }

        }
    }
}

@Composable

fun HolaMundoApp() {



     Text(text = "¡Hola Mundo!", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)



}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
MyApplicationTheme {

    HolaMundoApp()
}


}
package com.example.pr3

import android.R
import android.graphics.Color.rgb
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pr3.ui.theme.Pr3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pr3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    GreetingImage(message = "All tasks completed", from = "kereitov roman")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BirthdayCardPreview() {
    Pr3Theme  {
        GreetingImage(
            message = "All tasks completed",
            from = "kereitov roman"
        )
    }
}
@Composable
fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.padding( 6.dp)
            /*.background(color = Color(color = rgb(0, 0, 0)))*/
    ) {
        GreetingText(
            message = message,
            from = from,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)

        )
    }
}

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(

        modifier = Modifier.padding( 0
            .dp)
            .padding(0.dp)
            .background(color = Color(0xFFEADDFF))
            .widthIn(250.dp)
            .heightIn(650.dp)

    ) {
        Column(

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding( 16.dp)
                .padding(0.dp)
                .background(color = Color(0xFFEADDFF))
                .widthIn(250.dp)
                .heightIn(650.dp)

        ) {
            Text(
                text = message,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(0.dp)
                    .widthIn(200.dp),
                fontWeight = FontWeight.Bold
            )
            Spacer(
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = from,
                fontSize = 14.sp,
                modifier = Modifier.padding(0.dp)
                    .widthIn(250.dp)

            )
        }
    }
    /*
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding()
            .padding(end = 50.dp)
            .background(color = Color(0xFFEADDFF))

    ) {
        Text(
            text = message,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(0.dp),
            fontWeight = FontWeight.Bold
        )

        Text(
            text = from,
            fontSize = 12.sp,
            modifier = Modifier.padding(0.dp)

        )
    }*/
}

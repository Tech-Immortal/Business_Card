package com.example.business_card

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.business_card.ui.theme.Business_cardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Business_cardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCard(
                        name = "Harshul_Singh",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCard(name: String, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxSize()
        .background(color = Color(0xFF0D1D32))){
        Row(modifier = Modifier.weight(1f)){
            Image(
                painter = painterResource(id = R.drawable.logo01),
                contentDescription = null,
                modifier = Modifier.size(70.dp).padding(start = 2.dp, top = 16.dp)
            )
            Column(modifier = Modifier.padding(start = 2.dp, top = 20.dp)) {
                Text(text = "C.V.Raman", color = Color.White)
                Text(text = "Global University", color = Color.White)
            }
            Text(
                text = name,
                color = Color.White,
                modifier = Modifier.padding(start = 35.dp, top = 25.dp), fontSize = 23.sp)
        }
        Row(modifier = Modifier.weight(1f)){
            Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                        painter = painterResource(id = R.drawable.android_logo),
                        contentDescription = null,
                        modifier = Modifier.width(width = 200.dp)
                )
                Text(text = "android",
                    color = Color.White,
                    fontSize = 32.sp)
                Text(text = "Developer",
                    color = Color.White,
                    fontSize = 32.sp)
            }
        }
        Row(modifier = Modifier.weight(1f)){
            Column {
                Row(modifier = Modifier.padding(top = 80.dp)) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_phone_24),
                        contentDescription = "Phone Icon",
                        tint = Color(0xFFA4E4A1),
                        modifier = Modifier.padding(start = 20.dp, top = 10.dp))
                    Text(
                        text = "+91 9876543210",
                        color = Color.White,
                        modifier = Modifier.padding(start = 20.dp, top = 10.dp),
                        fontSize = 20.sp
                    )
                }
                Row {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_attach_email_24),
                        contentDescription = "Email Icon",
                        tint = Color(0xFFA4E4A1),
                        modifier = Modifier.padding(start = 20.dp, top = 10.dp)
                    )
                    Text(
                        text = "harshul9876@gmail.com",
                        color = Color.White,
                        modifier = Modifier.padding(start = 23.dp, top = 10.dp),
                        fontSize = 20.sp
                    )
                }
                Row {
                    Icon(
                        painter = painterResource(id = R.drawable.linkedin_svgrepo_com),
                        contentDescription = "Email Icon",
                        tint = Color(0xFFA4E4A1),
                        modifier = Modifier.padding(start = 20.dp, top = 10.dp).size(20.dp)
                    )
                    Text(
                        text = name,
                        color = Color.White,
                        modifier = Modifier.padding(start = 23.dp, top = 10.dp),
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    Business_cardTheme {
        BusinessCard("Harshul_Singh")
    }
}
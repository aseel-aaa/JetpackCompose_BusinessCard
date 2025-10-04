package com.example.businesscardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->
                BusinessCardApp(
                    modifier = Modifier
                        .padding(innerPadding)
                )
            }
        }
    }
}
@Composable
fun BusinessCardApp(modifier: Modifier = Modifier){
      Column (modifier=Modifier.fillMaxSize()
     .background(Color(0xFFD5E8D4)), horizontalAlignment = Alignment.CenterHorizontally
  ){

     Spacer(modifier = Modifier.weight(1f))

     Column(horizontalAlignment = Alignment.CenterHorizontally
     )
     {
         Image(
             painter = painterResource(R.drawable.android_logo),
             contentDescription = "Android Logo",
             modifier = modifier.size(110.dp),
         )

         Text(
             text = "Aseel Ahmed",
             fontSize = 30.sp,
             fontWeight = FontWeight.Bold,
             color = Color(0xFF2C3E2E)
         )
         Spacer(modifier = Modifier.height(6.dp))

         Text(
             text = "Android Developer Extraordinaire",
             fontSize = 20.sp,
             color = Color(0xFF3F7F3F),
             fontWeight = FontWeight.Bold
         )
     }

     Spacer(modifier = Modifier.weight(1f))

     Column( modifier = Modifier.padding(bottom = 50.dp)) {
         ContactInfo(Icons.Default.Phone, "+972 00-000-0000")
         ContactInfo(Icons.Default.Share, "@Android Dev")
         ContactInfo(Icons.Default.Email, "aseel.xxxx@gmail.com")
     }

 }

}



@Composable
fun ContactInfo(icon : ImageVector, text:String){
    Row(modifier= Modifier
        .padding(vertical = 8.dp)
      ){

        Icon(imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF3F7F3F),
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = text,
            fontSize = 15.sp,
            color =  Color(0xFF2C3E2E)
        )
    }
}


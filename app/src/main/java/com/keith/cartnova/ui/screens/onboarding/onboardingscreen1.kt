package com.keith.cartnova.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.keith.cartnova.R
import com.keith.cartnova.ui.theme.Pink70


@Composable
fun OnboardingScreen1(){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center


    ) {
        Image(
            painter = painterResource(R.drawable.product),
            contentDescription = "product",
            modifier = Modifier.size(size = 300.dp)

        )
        Spacer(modifier = Modifier.height(20.dp))





        Text(
            fontSize = 30.sp,
            text = "Welcome to CartNova",
            fontWeight = FontWeight.W700,
            fontFamily = FontFamily.Cursive,
            color = Pink70,




        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            text = "Debbie had taken George for granted for more than fifteen years now. He wasn't sure what exactly had made him choose this time and place to address the issue, but he decided that now was the time. He looked straight into her eyes and just as she was about to speak, turned away and walked out the door."
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(Pink70),
            shape = RoundedCornerShape(size = 10.dp),
            modifier = Modifier.width(350.dp)


            ) {
            Text(text = "Get Started")
        }

        Image(
            painter = painterResource(R.drawable.random),
            contentDescription = "random",
            modifier = Modifier.size(size =300.dp ),

            )
        Spacer(modifier = Modifier.height(20.dp))




    }

}

@Preview(showBackground = true)
@Composable
fun OnboardingScreen1Preview(){
    OnboardingScreen1()

}






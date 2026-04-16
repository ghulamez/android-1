package com.hussein.cartnova.ui.screens.onboarding


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussein.cartnova.R
import com.hussein.cartnova.navigation.Route_LOGIN
import com.hussein.cartnova.navigation.Route_REGISTRATION
import com.hussein.cartnova.ui.theme.ziii

@Composable
fun Onboardingscree1(
    navController: NavController
){
    Column(

        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.products),
            contentDescription = "products",
            modifier = Modifier.size(200.dp)



        )

        Spacer(modifier = Modifier.height(25.dp))


        Text(
            text = "Welcome to CartNova",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive,
            color = Color.Green

        )
        Spacer(modifier = Modifier.height(25.dp))




        Text(
            text = "Hey there, savvy shopper! 🌟 Cart Nova is here to supercharge your cart and make shopping a joy.",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,



        )
        Spacer(modifier = Modifier.height(25.dp))


        Button(
            onClick = {navController.navigate(Route_REGISTRATION)},
            colors = ButtonDefaults.buttonColors(ziii),
            shape = RoundedCornerShape(5.dp),
            modifier = Modifier.width(300.dp),
        )

        {
            Text(
                text = "Get Started"

        ) }


            }






    }



@Preview(showBackground = true)
@Composable

fun Onboardingscree1Preview(){
    Onboardingscree1(
        rememberNavController()
    )

}

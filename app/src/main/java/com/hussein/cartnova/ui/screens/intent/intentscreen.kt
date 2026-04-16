package com.hussein.cartnova.ui.screens.intent


import android.content.Intent
import android.provider.MediaStore
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussein.cartnova.R
import com.hussein.cartnova.navigation.Route_REGISTRATION
import com.hussein.cartnova.ui.theme.ziii

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun intentscreen(
    navController: NavController
){
    Column(

        modifier = Modifier.fillMaxSize()


    )


    {
        val mContext= LocalContext.current


        //To up bar
        TopAppBar(
            title = { Text(text = "Home") },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                }

            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "shop")
                }

                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Notifications, contentDescription = "notify")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = ziii,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,


                )
        )



     Column(
         modifier = Modifier
             .fillMaxSize()
             .paint(painter =painterResource(R.drawable.bg1), contentScale = ContentScale.FillBounds),
         horizontalAlignment = Alignment.CenterHorizontally,
         verticalArrangement = Arrangement.Center

     ) {
         // Pay Via Mpesa Button
         Button(
             onClick = {
                 val simToolKitLaunchIntent =
                     mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                 simToolKitLaunchIntent?.let { mContext.startActivity(it) }

             },
             colors = ButtonDefaults.buttonColors(containerColor = ziii),
             shape = RoundedCornerShape(5.dp),
             modifier = Modifier
                 .width(300.dp)
                 .padding(vertical = 8.dp)   // Better than multiple Spacers
         ) {
             Text(text = "Pay Via Mpesa")
         }

         // Share Button
         Button(
             onClick = {
                 val shareIntent=Intent(Intent.ACTION_SEND)
                 shareIntent.type="text/plain"
                 shareIntent.putExtra(Intent.EXTRA_TEXT, "https://github.com/gloryakinyi")
                 mContext.startActivity(Intent.createChooser(shareIntent, "Share"))
             },
             colors = ButtonDefaults.buttonColors(containerColor = ziii),
             shape = RoundedCornerShape(5.dp),
             modifier = Modifier
                 .width(300.dp)
                 .padding(vertical = 8.dp)
         ) {
             Text(text = "Share")
         }

         // Send Message Button
         Button(
             onClick = {
                 val smsIntent=Intent(Intent.ACTION_SENDTO)
                 smsIntent.data="smsto:0748893181".toUri()
                 smsIntent.putExtra("sms_body","Hello Glory,how was your day?")
                 mContext.startActivity(smsIntent)

             },
             colors = ButtonDefaults.buttonColors(containerColor = ziii),
             shape = RoundedCornerShape(5.dp),
             modifier = Modifier
                 .width(300.dp)
                 .padding(vertical = 8.dp)
         ) {
             Text(text = "Send Message")
         }

         // Email Button
         Button(
             onClick = {
                 val shareIntent = Intent(Intent.ACTION_SEND)
                 shareIntent.type = "text/plain"
                 shareIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf("akinyiglory2@gmail.com"))
                 shareIntent.putExtra(Intent.EXTRA_SUBJECT, "subject")
                 shareIntent.putExtra(Intent.EXTRA_TEXT, "Hello, this is the email body")
                 mContext.startActivity(shareIntent)
             },
             colors = ButtonDefaults.buttonColors(containerColor = ziii),
             shape = RoundedCornerShape(5.dp),
             modifier = Modifier
                 .width(300.dp)
                 .padding(vertical = 8.dp)
         ) {
             Text(text = "Email")
         }

         // Camera Button
         Button(
             onClick = { val cameraIntent=Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                 if (cameraIntent.resolveActivity(mContext.packageManager)!=null){
                     mContext.startActivity(cameraIntent)
                 }else{
                     println("Camera app is not available")
                 } },
             colors = ButtonDefaults.buttonColors(containerColor = ziii),
             shape = RoundedCornerShape(5.dp),
             modifier = Modifier
                 .width(300.dp)
                 .padding(vertical = 8.dp)
         ) {
             Text(text = "Camera")
         }

         // Call Now Button
         Button(
             onClick = {
                 val callIntent= Intent(Intent.ACTION_DIAL)
                 callIntent.data="tel:0748893181". toUri()
                 mContext.startActivity(callIntent)


             },
             colors = ButtonDefaults.buttonColors(containerColor = ziii),
             shape = RoundedCornerShape(5.dp),
             modifier = Modifier
                 .width(300.dp)
                 .padding(vertical = 8.dp)
         ) {
             Text(text = "Call Now")
         }
     }





     }




    }





@Preview(showBackground = true)
@Composable

fun intentscreenPreview(){
    intentscreen(
        rememberNavController()
    )
}



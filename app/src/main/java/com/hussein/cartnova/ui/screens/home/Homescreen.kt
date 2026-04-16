package com.hussein.cartnova.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussein.cartnova.R
import com.hussein.cartnova.navigation.Route_INTENTSCREEN
import com.hussein.cartnova.ui.theme.ziii

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Homescreen(
    navController: NavController
){
    Column(
        
        modifier = Modifier
            .fillMaxSize()
            .paint(painter =painterResource(R.drawable.bg1), contentScale = ContentScale.FillBounds),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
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


        //End of top u bar
        Spacer(modifier = Modifier.height(30.dp))
        //Search bar
        var search by remember { mutableStateOf("") }
        TextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            placeholder = { Text(text = "Search here your Products....") },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "des") }
        )

        //End of search bar
        Spacer(modifier = Modifier.height(30.dp))

        //featured catergories

        Text(
            text = "Featured Products",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 30.dp)

        )
        //endof catergories

        Spacer(modifier = Modifier.width(30.dp))


        //row layoutside by side
        Row(

            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.width(20.dp))
            Column(

            ) {
                Image(
                    painter = painterResource(R.drawable.gross),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 30.dp)

                )
                Button(
                    onClick = {navController.navigate(Route_INTENTSCREEN)},
                    colors = ButtonDefaults.buttonColors(ziii),
                    shape = RoundedCornerShape(5.dp),
                )

                {
                    Text(
                        text = "Shop Now!!!!"

                    )
                }


            }
            Spacer(modifier = Modifier.width(20.dp))
            Column() {
                Image(
                    painter = painterResource(R.drawable.gross),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 30.dp)

                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(ziii),
                    shape = RoundedCornerShape(5.dp),
                )

                {
                    Text(
                        text = "Sho Now!!!!"

                    )
                }


            }
            Spacer(modifier = Modifier.width(20.dp))
            Column() {
                Image(
                    painter = painterResource(R.drawable.gross),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 30.dp)

                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(ziii),
                    shape = RoundedCornerShape(5.dp),
                )

                {
                    Text(
                        text = "Sho Now!!!!"

                    )
                }


            }




        }

        //endofRow








    }















}

@Preview(showBackground = true)
@Composable

fun HomescreenPreview(){
    Homescreen(
        rememberNavController()
    )

}


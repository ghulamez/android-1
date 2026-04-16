package com.hussein.cartnova.ui.screens.auth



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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussein.cartnova.R
import com.hussein.cartnova.navigation.Route_LOGIN
import com.hussein.cartnova.ui.theme.ziii

@Composable
fun Registrationscreen(
    navController: NavController
){
    Column(
        //form to be in the center
        modifier = Modifier
            .fillMaxSize()
            .paint(painter =painterResource(R.drawable.bg1), contentScale = ContentScale.FillBounds),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.join),
            contentDescription = "products",
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Join Us At CartNova Here!!",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(20.dp))
        //Creatng fms
        //ach fld mst hav ts n vaabl t st ts n valshld csnd t th nmb f txt flds


        //Vaabls
        var usernme by remember { mutableStateOf("") }

        OutlinedTextField(
            value = usernme,
            onValueChange = { usernme = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "Enter UserName") },
            leadingIcon = { Icon(imageVector = Icons.Default.Person, contentDescription = "user") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = ziii,
                focusedBorderColor = ziii,
                unfocusedLeadingIconColor = ziii
        )
        )
        Spacer(modifier = Modifier.height(20.dp))

        var email by remember { mutableStateOf("") }
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "Enter EmailAddress") },
            leadingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = "email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = ziii,
                focusedBorderColor = ziii,
                unfocusedLeadingIconColor = ziii
            )
        )
        Spacer(modifier = Modifier.height(20.dp))
        var password by remember { mutableStateOf("") }
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "Enter Password") },
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = ziii,
                focusedBorderColor = ziii,
                unfocusedLeadingIconColor = ziii
            ),
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        var confirmpassword by remember { mutableStateOf("") }
        OutlinedTextField(
            value = confirmpassword,
            onValueChange = { confirmpassword = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "Re-enter Password") },
            leadingIcon = { Icon(imageVector = Icons.Default.Done, contentDescription = "email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = ziii,
                focusedBorderColor = ziii,
                unfocusedLeadingIconColor = ziii
            ),
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {navController.navigate(Route_LOGIN)},
            colors = ButtonDefaults.buttonColors(ziii),
            shape = RoundedCornerShape(5.dp),
            modifier = Modifier.width(300.dp),


        )

        {
            Text(
                text = "Register Here!!!"
            ) }
        Spacer(modifier = Modifier.height(20.dp))
        
        //clickable text
        TextButton(onClick = {navController.navigate(Route_LOGIN)}) {
            Text(
                text = "Already Have an Account?? Login"
            )
        }

        Image(
            painter = painterResource(R.drawable.reg),
            contentDescription = "products",
            modifier = Modifier.size(200.dp)
        )





























    }

}

@Preview(showBackground = true)
@Composable

fun RegistrationscreenPreview(){
    Registrationscreen(
        rememberNavController()
    )

}


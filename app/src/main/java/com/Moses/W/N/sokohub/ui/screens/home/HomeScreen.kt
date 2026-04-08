package com.serah.sokohub.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.Moses.W.N.sokohub.R
import com.Moses.W.N.sokohub.ui.theme.Yellow
import com.Moses.W.N.sokohub.ui.theme.Yellow
import com.Moses.W.N.sokohub.ui.theme.Yellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        //Top AppBar


        TopAppBar(
            title = { Text(text = "Home") },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                }
            },

            actions = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Cart"
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications"
                    )
                }
            },

            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Yellow,

                titleContentColor = androidx.compose.ui.graphics.Color.White,
                navigationIconContentColor = androidx.compose.ui.graphics.Color.White,
                actionIconContentColor = androidx.compose.ui.graphics.Color.White
            )

        )
        //End of TopAppBar
        Spacer(modifier = Modifier.height(20.dp))

        //Searchbar

        var search by remember { mutableStateOf("") }
        OutlinedTextField(
            value = search,
            onValueChange = {  search = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            leadingIcon = { Image(imageVector = Icons.Default.Search, contentDescription = "") },
            placeholder = { Text(text = "Search Products,Category......")  }
        )


        //End of Searchbar
        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = "Featured Products",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 20.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))

        //Row
        Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {

            Column() {
                Image(
                    painter= painterResource(R.drawable.img_1),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Groceries",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )
                Button(
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(Yellow),
                    onClick = {}



                ) {
                    Text(
                        text = "Shop Now",

                        )
                }






            }


            Spacer(modifier = Modifier.width(20.dp))
            Column() {
                Image(
                    painter= painterResource(R.drawable.img_5),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Groceries",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )
                Button(
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(Yellow),
                    onClick = {}



                ) {
                    Text(
                        text = "Shop Now",

                        )
                }






            }

            Spacer(modifier = Modifier.width(20.dp))
            Column() {
                Image(
                    painter= painterResource(R.drawable.img_2),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Groceries",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )
                Button(
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(Yellow),
                    onClick = {}



                ) {
                    Text(
                        text = "Shop Now",

                        )
                }






            }

            Spacer(modifier = Modifier.width(20.dp))
            Column() {
                Image(
                    painter= painterResource(R.drawable.img_3),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Groceries",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )
                Button(
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(Yellow),
                    onClick = {}



                ) {
                    Text(
                        text = "Shop Now",

                        )
                }






            }

            Spacer(modifier = Modifier.width(20.dp))
            Column() {
                Image(
                    painter= painterResource(R.drawable.img_4),
                    contentDescription = "grocery",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Groceries",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )
                Button(
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(Yellow),
                    onClick = {}



                ) {
                    Text(
                        text = "Shop Now",

                        )
                }






            }




        }







        //End of Row



























    }










}



@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(rememberNavController())



}


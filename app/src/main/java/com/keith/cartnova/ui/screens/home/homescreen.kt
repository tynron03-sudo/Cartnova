package com.keith.cartnova.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.keith.cartnova.R
import com.keith.cartnova.ui.theme.Pink70

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(){
    Column(
        modifier = Modifier.fillMaxSize()

    ) {
        //TopAppBar
        TopAppBar(
            title = { Text(text = "Home") },
            navigationIcon = {
                IconButton(
                    onClick = {},
                    ) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "menu")
                }

            },
            actions = {
                IconButton(
                    onClick = {},
                ) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "Cart")
                }
                IconButton(
                    onClick = {},
                ) {
                    Icon(imageVector = Icons.Default.Notifications, contentDescription = "Notify")
                }


            },
            colors = topAppBarColors(
                containerColor = Pink70,
                actionIconContentColor = Color.White,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White

                


            )


        )

        //End of TopAppBar
        Spacer(modifier = Modifier.height(20.dp))

        //Search Bar
        var search by remember { mutableStateOf("") }
        TextField(
            value = search,
            onValueChange = {search = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp , end = 20.dp),
            placeholder ={ Text(text = "Saerch for products, Category...") },
            leadingIcon = {Icon(imageVector = Icons.Default.Search, contentDescription = "")}
        )

        //End of Search Bar
        Spacer(modifier = Modifier.height(20.dp))


        Text(
            fontSize = 30.sp,
            text = "Featured Categories",
            fontWeight = FontWeight.W700,
            fontFamily = FontFamily.Cursive,
            color = Pink70,
            modifier = Modifier.padding(start = 25.dp),
            textAlign = TextAlign.Center




            )



        Spacer(modifier = Modifier.height(20.dp))
        //Row
        Row() {
            Column() {
                Image(
                    painter = painterResource(R.drawable.grocery),
                    contentDescription = "",
                    modifier = Modifier.size(size = 300.dp).clip(shape = RoundedCornerShape(size = 10.dp)),
                    contentScale = ContentScale.Crop

                )
                Text(
                    fontSize = 30.sp,
                    text = "Categories",
                    fontWeight = FontWeight.W700,
                    fontFamily = FontFamily.Cursive,
                    color = Pink70,
                    modifier = Modifier.padding(start = 50.dp),
                    textAlign = TextAlign.Center




                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(Pink70),
                    shape = RoundedCornerShape(size = 10.dp),
                    modifier = Modifier.width(350.dp)


                ) {
                    Text(text = "Get Started")
                }



            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
HomeScreen()

}






package com.Moses.W.N.sokohub.ui.screens.splash

import android.annotation.SuppressLint
import android.window.SplashScreenView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.Moses.W.N.sokohub.R
import com.Moses.W.N.sokohub.navigation.ROUT_ONBOARDING
import com.Moses.W.N.sokohub.ui.theme.Blue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun SplashScreenViewScreen (navController: NavController){

    //navigation

     val  coroutineScope = rememberCoroutineScope()
    coroutineScope.launch {

        delay(2000)
        navController.navigate(ROUT_ONBOARDING)


    }
    //end of navigation



    Column(

        modifier = Modifier
            .background(Blue)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Image(
            painter= painterResource(R.drawable.sokohub),
            contentDescription = "img",
            modifier = Modifier.size(250.dp)
        )



































    }

}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview(){
    SplashScreenViewScreen(rememberNavController())

}

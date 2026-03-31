package com.Moses.W.N.sokohub.ui.screens.onboading

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.Moses.W.N.sokohub.R

@Composable
fun OnBoardingScreen (){



    Column(
        modifier = Modifier.fillMaxSize()

    ) {
        Image(
            painter = painterResource(R.drawable.img), contentDescription = "product",
            modifier = Modifier.size(150.dp)


        )


























    }



}
@Preview(showBackground = true)
@Composable
fun OnBoardingScreenPreview (){
    OnBoardingScreen()
}

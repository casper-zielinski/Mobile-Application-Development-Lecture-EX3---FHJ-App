package com.fh.msd.ue4fhjoanneumapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.fh.msd.ue4fhjoanneumapp.composables.Header

@Composable
fun DashboardPage(toLogin: () -> Unit) {
    Header(toLogin, stringResource(R.string.dashboard))
    Image(
        painter = painterResource(R.drawable.fhj_logo),
        contentDescription = "FHJ Logo",
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxWidth()
    )
}
package com.example.mybusinesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybusinesscard.ui.theme.MyBusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyBusinessCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFE0FFE0))
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.7f)
                .padding(top = 60.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.android_logo),
                modifier = Modifier
                    .size(130.dp)
                    .background(color = Color.DarkGray),
                contentDescription = "Android Logo"
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.name),
                fontStyle = FontStyle.Italic,
                fontSize = 40.sp,
                color = Color.Black,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.title),
                color = Color(0xFF3ddc84),
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(0.3f)
                .padding(start = 64.dp, bottom = 32.dp)

        ) {
            ContactInformation(
                info = stringResource(R.string.phone_number),
                icon = Icons.Rounded.Phone,
                Modifier.fillMaxWidth()
            )
            ContactInformation(
                info = stringResource(R.string.social_media_handle),
                icon = Icons.Rounded.Share,
                Modifier.fillMaxWidth()
            )
            ContactInformation(
                info = stringResource(R.string.email_id),
                icon = Icons.Rounded.Email,
                Modifier.fillMaxWidth()
            )
        }

    }
}


@Composable
fun ContactInformation(
    info: String,
    icon: ImageVector,
    modifier: Modifier = Modifier)
{
    Row (
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
            .padding(bottom = 8.dp)
    ){
        Icon(
            icon,
            tint = Color(0xFF3ddc84),
            contentDescription = null,
        )

        Spacer(Modifier.width(16.dp))

        Text(
            text = info,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            modifier = modifier.fillMaxWidth()
        )
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyBusinessCardTheme {
        BusinessCard()
    }
}
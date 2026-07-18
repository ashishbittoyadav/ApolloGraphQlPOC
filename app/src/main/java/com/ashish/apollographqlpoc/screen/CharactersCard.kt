package com.ashish.apollographqlpoc.screen

import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.shapes.Shape
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.palette.graphics.Palette
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.ashish.apollographqlpoc.GetCharactersQuery

@Composable
fun CharacterCard(modifier: Modifier = Modifier,data: GetCharactersQuery.Result) {

    var dominantColor by remember { mutableStateOf(Color.Gray) }

    Card(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable(enabled = true) {
            },
        colors = CardDefaults.cardColors(
            containerColor = dominantColor,
            contentColor = oppositeColor(dominantColor)
        ),
        elevation = CardDefaults.cardElevation(hoveredElevation = 15.dp)
    ) {
        Row(modifier= Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly){
            Column(
                modifier = Modifier
                    .weight(1f),
            ) {
                TextWithTitleAndValue(title = "Name", value = data.name ?: "")
                TextWithTitleAndValue(title = "Gender", value = data.gender ?: "")
                TextWithTitleAndValue(title = "Species", value = data.species ?: "")
            }
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(data.image)
                    .allowHardware(false)
                    .build(),
                contentDescription = data.species,
                modifier = Modifier.clip(
                RoundedCornerShape(10.dp)),
                onSuccess = { success ->
                    val bitmap = (success.result.drawable as? BitmapDrawable)?.bitmap

                    bitmap?.let {
                        val palette = Palette.from(it).generate()

                        val colorInt = palette.getDominantColor(android.graphics.Color.GRAY)
                        dominantColor = Color(colorInt)
                    }

                }
            )
        }
    }
}

@Composable
fun TextWithTitleAndValue(modifier: Modifier = Modifier,title: String,value: String) {
    Row {
        Text(text = "$title: ", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
        Text(text = value,style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.W500))
    }
}

fun oppositeColor(color: Color): Color {
    return Color(
        red = 1f - color.red,
        green = 1f - color.green,
        blue = 1f - color.blue,
        alpha = color.alpha
    )
}
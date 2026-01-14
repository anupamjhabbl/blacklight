package com.example.myapplication.presentation.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.domain.entity.ColorEntity
import com.example.myapplication.presentation.viewModels.BlackLightViewModel

@Composable
fun BlackLight(modifier: Modifier) {
    val viewModel: BlackLightViewModel = viewModel()
    val screenState by viewModel.screenState.observeAsState()

    LaunchedEffect(Unit) {
        viewModel.init()
    }

    val colorMap: Map<ColorEntity, Long> = mapOf(
        ColorEntity.RED to 0xFFF57C00,
        ColorEntity.BLUE to 0xFF64B5F6,
        ColorEntity.YELLOW to 0xFFFFC107,
        ColorEntity.GREEN to 0xFF7CB342,
        ColorEntity.GREY to 0xFF9E9E9E
    )

    if (screenState?.isGameOver == true) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Game Over",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Score: ${screenState?.score ?: 0}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { viewModel.restart() }
            ) {
                Text(
                    text = "Restart The Game",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    } else {

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.White)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .border(1.dp, Color(0xFF66BB6A)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Score: ${screenState?.score ?: 0}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    ColorBox(
                        modifier = Modifier.weight(1f),
                        color = Color(colorMap[screenState?.statusColor?.get(0)] ?: 0),
                        position = 0,
                        onClick = { viewModel.checkResult(it) }
                    )
                    ColorBox(
                        modifier = Modifier.weight(1f),
                        color = Color(colorMap[screenState?.statusColor?.get(1)] ?: 0),
                        position = 1,
                        onClick = { viewModel.checkResult(it) }
                    )
                }

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    ColorBox(
                        modifier = Modifier.weight(1f),
                        color = Color(colorMap[screenState?.statusColor?.get(2)] ?: 0),
                        position = 2,
                        onClick = { viewModel.checkResult(it) }
                    )
                    ColorBox(
                        modifier = Modifier.weight(1f),
                        color = Color(colorMap[screenState?.statusColor?.get(3)] ?: 0),
                        position = 3,
                        onClick = { viewModel.checkResult(it) }
                    )
                }
            }
        }
    }
}

@Composable
fun ColorBox(
    modifier: Modifier = Modifier,
    color: Color,
    position: Int,
    onClick: (Int) -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color)
            .clickable {
                onClick(position)
            }
    )
}

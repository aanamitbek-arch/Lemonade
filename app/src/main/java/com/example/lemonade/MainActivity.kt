package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

@Composable
fun LemonApp() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LemonadeGame()
    }
}

@Composable
fun LemonadeGame() {

    // Қолданба кезеңі: 1-ден 4-ке дейін
    var currentStep by remember { mutableIntStateOf(1) }

    // Лимонды сығу үшін қажетті реттер
    var squeezeCount by remember { mutableIntStateOf(0) }

    // Әр кезеңге сәйкес мәтін мен сурет таңдау
    val (textRes, imageRes) = when (currentStep) {
        1 -> stringResource(R.string.tap_lemon_tree) to R.drawable.lemon_tree
        2 -> stringResource(R.string.keep_tapping_lemon) to R.drawable.lemon_squeeze
        3 -> stringResource(R.string.tap_lemonade_to_drink) to R.drawable.lemon_drink
        else -> stringResource(R.string.tap_empty_glass) to R.drawable.lemon_restart
    }

    // Лимон сығу үшін кездейсоқ реттер
    if (currentStep == 2 && squeezeCount == 0) {
        squeezeCount = Random.nextInt(2, 5) // 2,3,4 арасында кездейсоқ
    }

    // Column: мәтін мен кескінді тігінен орналастыру
    Column(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = textRes,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(imageRes),
            contentDescription = textRes,
            modifier = Modifier
                .clickable {

                    when (currentStep) {
                        1 -> currentStep = 2 // ағашты басқанда лимонға ауысу
                        2 -> {
                            squeezeCount--
                            if (squeezeCount <= 0) currentStep = 3 // лимон сығу аяқталды
                        }
                        3 -> currentStep = 4 // лимонадты ішу
                        4 -> currentStep = 1 // бос стакан -> қайтадан бастау
                    }
                }
                .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
                .clip(RoundedCornerShape(8.dp))
        )
    }
}
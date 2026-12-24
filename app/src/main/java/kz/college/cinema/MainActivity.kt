package kz.college.cinema

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(Modifier.fillMaxSize()) { CinemaScreen() }
            }
        }
    }
}

@Composable
fun CinemaScreen() {
    // true = орын бос емес
    val seats = remember {
        mutableStateMapOf<Int, Boolean>().apply { for (n in 1..20) put(n, n == 4 || n == 5) }
    }
    var input by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    val number = input.toIntOrNull() ?: 0

    Column(
        Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Кинотеатр", fontSize = 28.sp)
        Text("Сеанс 19:00 · Зал 1")
        Text("━━━━ ЭКРАН ━━━━", color = Color.Cyan)
        for (row in (1..20).chunked(4)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (n in row) {
                    val color = when {
                        seats[n] == true -> Color.Gray
                        n == number -> Color(0xFF22C55E)
                        n > 16 -> Color(0xFFA855F7)
                        else -> Color(0xFF3B82F6)
                    }
                    Button(
                        onClick = { input = n.toString(); message = "" },
                        modifier = Modifier.width(72.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.White)
                    ) { Text("$n") }
                }
            }
        }
        OutlinedTextField(value = input, onValueChange = { input = it; message = "" }, label = { Text("Орын нөмірі") })
        Text("Бағасы: " + if (number in seats) "${ticketPrice(number)} тг" else "—")
        Button(onClick = { message = selectSeat(seats, number) }) { Text("Брондау") }
        Text(message)
    }
}
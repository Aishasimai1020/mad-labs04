package tz.ac.suza.cupcakeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Screen where the user selects a pickup date.
 */
@Composable
fun PickupScreen(
    onNextButtonClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val dates = listOf("Today", "Tomorrow", "In 3 Days")
    var selectedDate by remember { mutableStateOf(dates[0]) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Choose Pickup Date:", modifier = Modifier.padding(bottom = 16.dp))
        dates.forEach { date ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                RadioButton(
                    selected = (selectedDate == date),
                    onClick = { selectedDate = date }
                )
                Text(date, modifier = Modifier.padding(start = 8.dp))
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = { onNextButtonClicked(selectedDate) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Next")
        }
    }
}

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
 * Screen where the user selects the flavor of the cupcakes.
 */
@Composable
fun FlavorScreen(
    onNextButtonClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val flavors = listOf("Vanilla", "Chocolate", "Red Velvet", "Salted Caramel")
    var selectedFlavor by remember { mutableStateOf(flavors[0]) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Choose Flavor:", modifier = Modifier.padding(bottom = 16.dp))
        flavors.forEach { flavor ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                RadioButton(
                    selected = (selectedFlavor == flavor),
                    onClick = { selectedFlavor = flavor }
                )
                Text(flavor, modifier = Modifier.padding(start = 8.dp))
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = { onNextButtonClicked(selectedFlavor) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Next")
        }
    }
}

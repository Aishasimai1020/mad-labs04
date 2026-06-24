package tz.ac.suza.cupcakeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Screen where the user starts the order by selecting the quantity of cupcakes.
 */
@Composable
fun StartOrderScreen(
    onQuantitySelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Order Cupcakes", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))
        listOf(1, 6, 12).forEach { qty ->
            Button(
                onClick = { onQuantitySelected(qty) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) {
                Text("$qty Cupcakes")
            }
        }
    }
}

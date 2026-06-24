package tz.ac.suza.cupcakeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tz.ac.suza.cupcakeapp.data.OrderUiState

/**
 * Screen that shows the order summary and allows sharing the order.
 */
@Composable
fun SummaryScreen(
    orderUiState: OrderUiState,
    onSendButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Order Summary", fontSize = 22.sp, modifier = Modifier.padding(bottom = 16.dp))
        Text("Quantity: ${orderUiState.quantity}", modifier = Modifier.padding(vertical = 4.dp))
        Text("Flavor: ${orderUiState.flavor}", modifier = Modifier.padding(vertical = 4.dp))
        Text("Pickup Date: ${orderUiState.date}", modifier = Modifier.padding(vertical = 4.dp))
        Text("Total Price: $${orderUiState.price}", fontSize = 18.sp, modifier = Modifier.padding(vertical = 12.dp))

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = onSendButtonClicked,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Send Order")
        }
    }
}

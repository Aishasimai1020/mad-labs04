package tz.ac.suza.cupcakeapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import tz.ac.suza.cupcakeapp.data.OrderUiState

private const val PRICE_PER_CUPCAKE = 2.00

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setQuantity(numberCupcakes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                quantity = numberCupcakes,
                price = numberCupcakes * PRICE_PER_CUPCAKE,
            )
        }
    }

    fun setFlavor(desiredFlavor: String) {
        _uiState.update { currentState ->
            currentState.copy(flavor = desiredFlavor)
        }
    }

    fun setDate(pickupDate: String) {
        _uiState.update { currentState ->
            currentState.copy(date = pickupDate)
        }
    }

    fun toggleTheme(isDark: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(isDarkTheme = isDark)
        }
    }
}

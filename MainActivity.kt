package tz.ac.suza.cupcakeapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import tz.ac.suza.cupcakeapp.data.OrderUiState
import tz.ac.suza.cupcakeapp.ui.FlavorScreen
import tz.ac.suza.cupcakeapp.ui.PickupScreen
import tz.ac.suza.cupcakeapp.ui.SettingsScreen
import tz.ac.suza.cupcakeapp.ui.StartOrderScreen
import tz.ac.suza.cupcakeapp.ui.SummaryScreen
import tz.ac.suza.cupcakeapp.viewmodel.OrderViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: OrderViewModel = viewModel()
            val uiState: OrderUiState = viewModel.uiState.collectAsState().value

            MaterialTheme(
                colorScheme = if (uiState.isDarkTheme) darkColorScheme() else lightColorScheme()
            ) {
                CupcakeApp(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CupcakeApp(viewModel: OrderViewModel) {
    val navController = rememberNavController()
    val uiState: OrderUiState = viewModel.uiState.collectAsState().value
    val context = LocalContext.current

    val backStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = backStackEntry?.destination?.route ?: "start"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cupcake App") },
                navigationIcon = {
                    if (currentRoute != "start") {
                        TextButton(onClick = { navController.navigateUp() }) {
                            Text("< Back", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            if (currentRoute == "start") {
                ExtendedFloatingActionButton(
                    text = { Text("⚙ Settings") },
                    icon = {},
                    onClick = { navController.navigate("settings") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "start",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("start") {
                StartOrderScreen(
                    onQuantitySelected = { qty: Int ->
                        viewModel.setQuantity(qty)
                        navController.navigate("flavor")
                    }
                )
            }
            composable("flavor") {
                FlavorScreen(
                    onNextButtonClicked = { flavor: String ->
                        viewModel.setFlavor(flavor)
                        navController.navigate("pickup")
                    }
                )
            }
            composable("pickup") {
                PickupScreen(
                    onNextButtonClicked = { date: String ->
                        viewModel.setDate(date)
                        navController.navigate("summary")
                    }
                )
            }
            composable("summary") {
                SummaryScreen(
                    orderUiState = uiState,
                    onSendButtonClicked = {
                        shareOrder(
                            context,
                            uiState.quantity,
                            uiState.flavor,
                            uiState.date,
                            uiState.price.toString()
                        )
                    }
                )
            }
            composable("settings") {
                SettingsScreen(
                    isDarkTheme = uiState.isDarkTheme,
                    onThemeChanged = { isDark: Boolean ->
                        viewModel.toggleTheme(isDark)
                    }
                )
            }
        }
    }
}

fun shareOrder(context: Context, qty: Int, flavor: String, date: String, price: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "New Cupcake Order")
        putExtra(Intent.EXTRA_TEXT, "I ordered $qty $flavor cupcakes for $date. Total: $price!")
    }
    context.startActivity(Intent.createChooser(intent, "Share Order via"))
}

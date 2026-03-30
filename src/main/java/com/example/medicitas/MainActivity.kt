package com.example.medicitas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.filled.Timer
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.medicitas.ui.theme.MedicitasTheme


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MedicitasTheme {
                mainApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun mainApp(){
    val navController= rememberNavController()
    Scaffold(
        topBar ={
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Hospital General CUA",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "principal", modifier = Modifier.padding(innerPadding)) {
            composable("principal") { FirstScreen(navController) }
            composable("second_screen/{nombre}/{apellido}") { backStackEntry ->
                val name = backStackEntry.arguments?.getString("nombre") ?: ""
                val lastName = backStackEntry.arguments?.getString("apellido") ?: ""
                SecondScreen(navController,name,lastName)
            }
            composable("thirdScreen/{nombre}/{telefono}/{fecha}/{hora}") { backStackEntry ->
                ThirdScreen(
                    navController = navController,
                    nombre = backStackEntry.arguments?.getString("nombre") ?: "",
                    telefono = backStackEntry.arguments?.getString("telefono") ?: "",
                    fecha = backStackEntry.arguments?.getString("fecha") ?: "",
                    hora = backStackEntry.arguments?.getString("hora") ?: "",
                )
            }
        }
    }
}

@Composable
fun FirstScreen(navController: NavController) {
    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    val bmodifier = Modifier.padding(16.dp)
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Column( horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "BIENVENIDO",
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
            )
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") }
            )
            OutlinedTextField(
                value = telefono,
                onValueChange = { input ->
                    val digitsOnly = input.filter { it.isDigit() }
                    if (digitsOnly.length <= 10) {
                        telefono = digitsOnly
                    }
                },
                label = { Text("Teléfono") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            )

            Button(onClick =
                {
                    if(nombre.isNotBlank() && telefono.isNotBlank() && telefono.length == 10)
                    {
                        navController.navigate("second_screen/$nombre/$telefono")
                    }
                },
                enabled = nombre.isNotBlank() && telefono.isNotBlank() && telefono.length == 10,
                modifier = bmodifier
            ){

                Text("Continuar")
            }
        }
    }

}

@Composable
fun SecondScreen(navController: NavController, nombre: String, telefono: String) {
    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Elija La fecha y hora para agendar su cita Sr/sra $nombre",
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))
            SelectorFecha(onFechaSeleccionada = {fecha = it})
            Spacer(modifier = Modifier.height(20.dp))
            SelectorHora(onHoraSeleccionada = {hora = it})
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if(fecha.isNotBlank() && hora.isNotBlank()) {
                        val fechaLimpia = fecha.replace("/", "-")
                        navController.navigate("thirdScreen/$nombre/$telefono/$fechaLimpia/$hora")
                    }
                },
                enabled = fecha.isNotBlank() && hora.isNotBlank()
            ) {
                Text("Confirmar Cita")
            }

        }
    }
}
@Composable
fun ThirdScreen(navController: NavController, nombre: String, telefono: String, fecha: String, hora: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("CITA AGENDADA CON ÉXITO")
            Spacer(modifier = Modifier.height(20.dp))
            Text("Nombre del Paciente: $nombre",style=MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(20.dp))
            Text("Teléfono : $telefono",style=MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(20.dp))
            Text("Fecha de la Cita: $fecha",style=MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(20.dp))
            Text("Hora de la Cita: $hora",style=MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(15.dp))
            Button(onClick = { navController.navigate("principal") {
                popUpTo("principal") { inclusive = true }
            }}) {
                Text("Volver al Inicio")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorFecha(onFechaSeleccionada: (String) -> Unit) {
    val datePickerState = rememberDatePickerState()
    var showDialog by remember { mutableStateOf(false) }
    var textoBoton by remember { mutableStateOf("Seleccionar Fecha") }

    Column {
        Button(onClick = { showDialog = true }) {
            Text(text = textoBoton)
        }

        if (showDialog) {
            DatePickerDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    TextButton(onClick = {
                        val date = datePickerState.selectedDateMillis
                        if (date != null) {
                            val formato = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                            val fechaFinal = formato.format(date)

                            textoBoton = "Fecha: $fechaFinal"
                            onFechaSeleccionada(fechaFinal)
                        }
                        showDialog = false
                    }) { Text("Aceptar") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorHora(onHoraSeleccionada: (String) -> Unit) {
    val timePickerState = rememberTimePickerState(
        initialHour = 8, // Empezamos en una hora válida por defecto
        initialMinute = 0,
        is24Hour = true
    )
    var showDialog by remember { mutableStateOf(false) }
    var textoBoton by remember { mutableStateOf("Seleccionar Hora") }
    var mensajeError by remember { mutableStateOf("") }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(
            onClick = { showDialog = true }
        ) {
            Icon(Icons.Default.Timer, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(text = if (mensajeError.isEmpty()) textoBoton else "Hora No Válida")
        }

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    TextButton(onClick = {
                        val hora = timePickerState.hour

                        if (hora in 6..17 || (hora == 18 && timePickerState.minute == 0)) {
                            val horaFinal = "${String.format("%02d", hora)}:${String.format("%02d", timePickerState.minute)}"

                            textoBoton = "Hora: $horaFinal"
                            mensajeError = ""
                            onHoraSeleccionada(horaFinal)
                            showDialog = false
                        } else {
                            mensajeError = "El consultorio solo atiende de 06:00 a 18:00"
                        }
                    }) { Text("Confirmar") }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) { Text("Cancelar") }
                },
                title = { Text("Seleccionar Hora") },
                text = {
                    TimePicker(state = timePickerState)
                }
            )
        }
    }
}

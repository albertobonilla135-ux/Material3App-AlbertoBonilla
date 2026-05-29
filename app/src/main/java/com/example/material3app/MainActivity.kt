package com.example.material3app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {

    var selectedScreen by remember {
        mutableStateOf(0)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Material 3 App",
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = {}
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                },

                actions = {

                    IconButton(
                        onClick = {}
                    ) {

                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = null
                        )
                    }
                }
            )
        },

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = selectedScreen == 0,
                    onClick = {
                        selectedScreen = 0
                    },
                    icon = {
                        Icon(Icons.Default.Home, null)
                    },
                    label = {
                        Text("Inicio")
                    }
                )

                NavigationBarItem(
                    selected = selectedScreen == 1,
                    onClick = {
                        selectedScreen = 1
                    },
                    icon = {
                        Icon(Icons.Default.GridView, null)
                    },
                    label = {
                        Text("Tecnologías")
                    }
                )

                NavigationBarItem(
                    selected = selectedScreen == 2,
                    onClick = {
                        selectedScreen = 2
                    },
                    icon = {
                        Icon(Icons.Default.Settings, null)
                    },
                    label = {
                        Text("Ajustes")
                    }
                )
            }
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when (selectedScreen) {

                0 -> HomeScreen()

                1 -> TechnologyScreen()

                2 -> SettingsScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {

    var textFieldValue by remember {
        mutableStateOf("")
    }

    var sliderValue by remember {
        mutableStateOf(40f)
    }

    var switchState by remember {
        mutableStateOf(false)
    }

    var showDialog by remember {
        mutableStateOf(false)
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)

    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp)
        ) {

            Box(

                modifier = Modifier
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        )
                    )
                    .padding(24.dp)

            ) {

                Column {

                    Text(
                        text = "Bienvenido",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Aplicación Jetpack Compose y Material 3",
                        color = Color.White
                    )
                }
            }
        }
        OutlinedTextField(
            value = textFieldValue,
            onValueChange = {
                textFieldValue = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Ingresa tu nombre")
            },

            leadingIcon = {

                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            }
        )

        Column {

            Text(
                text = "Nivel: ${sliderValue.toInt()}"
            )

            Slider(
                value = sliderValue,
                onValueChange = {
                    sliderValue = it
                },
                valueRange = 0f..100f
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Modo Oscuro"
            )

            Spacer(modifier = Modifier.width(12.dp))

            Switch(
                checked = switchState,
                onCheckedChange = {
                    switchState = it
                }
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            AssistChip(
                onClick = {},
                label = {
                    Text("Compose")
                }
            )

            FilterChip(
                selected = true,
                onClick = {},
                label = {
                    Text("Material 3")
                }
            )
        }

        Button(
            onClick = {
                showDialog = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Mostrar Dialog")
        }

        if (showDialog) {

            AlertDialog(

                onDismissRequest = {
                    showDialog = false
                },

                confirmButton = {

                    TextButton(
                        onClick = {
                            showDialog = false
                        }
                    ) {
                        Text("Aceptar")
                    }
                },

                dismissButton = {

                    TextButton(
                        onClick = {
                            showDialog = false
                        }
                    ) {
                        Text("Cancelar")
                    }
                },

                title = {
                    Text("Jetpack Compose")
                },

                text = {
                    Text("Este Aplicacion Hecha Por Alberto Bonilla usando Material3.")
                }
            )
        }
    }
}

@Composable
fun TechnologyScreen() {

    val technologies = listOf(
        Pair("Android", Icons.Default.PhoneAndroid),
        Pair("Compose", Icons.Default.Brush),
        Pair("Material3", Icons.Default.Palette),
        Pair("Kotlin", Icons.Default.Code),
        Pair("UI Design", Icons.Default.DesignServices),
        Pair("Jetpack", Icons.Default.RocketLaunch)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Tecnologías",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            verticalArrangement = Arrangement.spacedBy(14.dp),

            horizontalArrangement = Arrangement.spacedBy(14.dp)

        ) {

            items(technologies) { item ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clickable { },

                    shape = RoundedCornerShape(24.dp),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 8.dp
                    ),

                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                ) {

                    Column(

                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),

                        horizontalAlignment = Alignment.CenterHorizontally,

                        verticalArrangement = Arrangement.Center

                    ) {

                        Box(

                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .background(
                                    MaterialTheme.colorScheme.primaryContainer
                                ),

                            contentAlignment = Alignment.Center

                        ) {

                            Icon(
                                imageVector = item.second,
                                contentDescription = null,
                                modifier = Modifier.size(36.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = item.first,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {

        Text(
            text = "Ajustes",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Configuración General",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Agregar configuraciones."
                )
            }
        }
    }
}
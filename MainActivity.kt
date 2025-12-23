package com.example.ca2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.MaterialTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNav()
            }
        }
    }
}

@Composable
fun AppNav() {
//    var currentScreen by remember { mutableStateOf(0) }
    val nav= rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "home",
        modifier = Modifier
            .fillMaxSize()
    ) {
        composable("home") { HomeScreen(nav) }
        composable("search") { SearchScreen(nav) }
        composable("notification") { NotificationScreen(nav) }
        composable("setting") { SettingsScreen(nav) }
    }
}

@Composable
fun HomeScreen(nav: NavController) {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to Home Screen")
        Text(
            text = "Ayush sahu 12321402",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            Toast.makeText(context, "Hello from Home!", Toast.LENGTH_SHORT).show()
        }) {
            Text("Show Toast")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick={nav.navigate("search")})
        {
            Text("Go to Search Screen")
        }
    }
}

@Composable
fun SearchScreen(nav: NavController) {
    var name by remember { mutableStateOf("") }
    var advanced by remember { mutableStateOf(false) }
    var range by remember { mutableStateOf(30f) }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Search") },
            placeholder = {Text("abc")}
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = advanced, onCheckedChange = { advanced = it })
            Text("Advanced Search")
        }

        Text("Range: ${range.toInt()}")
        Slider(
            value = range,
            onValueChange = { range = it },
            valueRange = 0f..100f
        )

        Text("Query: $name")
        Spacer(modifier=Modifier.height(10.dp))

        Button(onClick={nav.navigate("notification")},modifier=Modifier.fillMaxWidth().padding(10.dp))
        {
            Text("Go to Notification Screen")
        }

        Spacer(modifier=Modifier.height(10.dp))

        Button(onClick={nav.popBackStack()},modifier=Modifier.fillMaxWidth().padding(10.dp))
        {
            Text("Go Back")
        }

    }
}

@Composable
fun NotificationScreen(nav: NavController) {
    var priority by remember { mutableStateOf("High") }
    var enabled by remember { mutableStateOf(true) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Notification Priority")

        listOf("High", "Medium", "Low").forEach {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = priority == it,
                    onClick = { priority = it }
                )
                Text(it)
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = enabled, onCheckedChange = { enabled = it })
            Text("Enable Notifications")
        }

        Spacer(modifier=Modifier.height(10.dp))
        Button(onClick={nav.navigate("setting")},modifier=Modifier.fillMaxWidth().padding(10.dp))
        {
            Text("Go to Settings Screen")
        }

        Spacer(modifier=Modifier.height(10.dp))
        Button(onClick={nav.popBackStack()},modifier=Modifier.fillMaxWidth().padding(10.dp))
        {
            Text("Go to Back")
        }
    }
}

@Composable
fun SettingsScreen(nav: NavController) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var darkMode by remember { mutableStateOf(false) }
    var accepted by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            placeholder = {Text("ABC")}
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            placeholder = {Text("abc@gmail.com")}
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = darkMode, onCheckedChange = { darkMode = it })
            Text("Dark Mode")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = accepted, onCheckedChange = { accepted = it })
            Text("Accept Terms")
        }

        Spacer(modifier=Modifier.height(10.dp))
        Button(onClick={nav.popBackStack()},modifier=Modifier.fillMaxWidth().padding(10.dp))
        {
            Text("Go to Back")
        }
    }
}
@Preview(showBackground = true,showSystemUi = false)
@Composable
fun AppnavPreview() {
    MaterialTheme {
        AppNav()
    }
}

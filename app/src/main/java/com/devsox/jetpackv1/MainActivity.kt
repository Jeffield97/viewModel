package com.devsox.jetpackv1

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.devsox.jetpackv1.ui.viewModel.CounterViewModel
import com.devsox.jetpackv1.ui.theme.Jetpackv1Theme
import com.devsox.jetpackv1.ui.theme.RetrofitViewModel
import com.devsox.jetpackv1.ui.viewModel.CharactersViewModel

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Jetpackv1Theme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                   // screenCounter()
                    screenCharacter()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Jetpackv1Theme {
        Greeting("Android")
    }
}

@Composable
fun screenCharacter(viewModel: RetrofitViewModel) {
    val characters = viewModel.character.value
    LaunchedEffect(Unit) {
        viewModel.loaderCharacter()
    }
    Text(text = characters.name)
}

@Composable
fun screenCounter(viewModel: CounterViewModel = viewModel(), modifier: Modifier = Modifier) {
    val counterValue by viewModel.counter
    Column(
        modifier
            .padding(30.dp)
            .fillMaxWidth()
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Valor contador ${counterValue}")
        Button(onClick = { viewModel.increment() }) {
            Text("Increment")
        }
        Button(onClick = { viewModel.decrement() }) {
            Text("Decrement")
        }
    }
}

@Composable
fun screenCharacter(viewmodel: CharactersViewModel = viewModel()) {
    val characters: List<String> = viewmodel.character
    var newCharacter by remember { mutableStateOf("")}
    Column(
        Modifier
            .padding(30.dp)
            .fillMaxWidth()
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        for (character in characters) {
            Text(character)
        }
        OutlinedTextField(
            value = newCharacter,
            onValueChange = { newCharacter = it },
            label = { Text("Nuevo personaje") }
        )
        Button(onClick = { viewmodel.addCharacter(newCharacter) }) {
            Text("Agregar")
        }

    }

}
package com.atividade_android


import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TaskScreen()
        }
    }
}

@Composable
fun TaskScreen() {

    var title by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Not Done") }
    var priority by remember { mutableStateOf("Low") }
    var dateText by remember { mutableStateOf("Choose Date") }
    var timeText by remember { mutableStateOf("Choose Time") }

    val context = androidx.compose.ui.platform.LocalContext.current
    val calendar = Calendar.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Title")

        TextField(
            value = title,
            onValueChange = { title = it },
            placeholder = { Text("Enter Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Status")

        Row {
            RadioButton(
                selected = status == "Done",
                onClick = { status = "Done" }
            )
            Text("Done")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(
                selected = status == "Not Done",
                onClick = { status = "Not Done" }
            )
            Text("Not Done")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Priority")

        Row {
            RadioButton(
                selected = priority == "Low",
                onClick = { priority = "Low" }
            )
            Text("Low")

            RadioButton(
                selected = priority == "Medium",
                onClick = { priority = "Medium" }
            )
            Text("Medium")

            RadioButton(
                selected = priority == "High",
                onClick = { priority = "High" }
            )
            Text("High")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Time and Date")

        Row {

            Button(onClick = {

                DatePickerDialog(
                    context,
                    { _, y, m, d ->
                        dateText = "$d/${m + 1}/$y"
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).show()

            }) {
                Text(dateText)
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {

                TimePickerDialog(
                    context,
                    { _, h, m ->
                        timeText = "$h:$m"
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true
                ).show()

            }) {
                Text(timeText)
            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Button(onClick = {}) {
                Text("Cancel")
            }

            Button(onClick = {}) {
                Text("Reset")
            }

            Button(onClick = {}) {
                Text("Submit")
            }
        }
    }
}
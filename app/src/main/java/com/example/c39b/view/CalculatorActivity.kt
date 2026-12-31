//package com.example.c39b
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.focus.focusProperties
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.example.c39b.ui.theme.C39BTheme
//
//class CalculatorActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            C39BTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    CalculatorScreen(modifier = Modifier.padding(innerPadding))
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun CalculatorScreen(modifier: Modifier = Modifier) {
//    val a by remember { mutableStateOf("") }
//    val b by remember { mutableStateOf("") }
//    var result by remember { mutableStateOf("") }
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        OutlinedTextField(
//            value = a,
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Enter a") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .focusProperties { canFocus = false }
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = b,
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Enter b") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .focusProperties { canFocus = false }
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(
//            onClick = {
//                val x = a.toIntOrNull()
//                val y = b.toIntOrNull()
//                result = if (x != null && y != null) "${x + y}" else "Invalid input"
//            }
//        ) {
//            Text("Add")
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(text = "Sum is: $result", fontSize = 20.sp)
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun CalculatorPreview() {
//    C39BTheme {
//        CalculatorScreen()
//    }
//}
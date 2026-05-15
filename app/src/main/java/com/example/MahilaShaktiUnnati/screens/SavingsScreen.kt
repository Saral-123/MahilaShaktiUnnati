package com.example.MahilaShaktiUnnati.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.MahilaShaktiUnnati.database.AppDatabase
import com.example.MahilaShaktiUnnati.model.Savings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import android.widget.Toast

@Composable
fun SavingsScreen() {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val savingsDao = db.savingsDao()

    var memberName by remember {
        mutableStateOf("")
    }

    var savingsAmount by remember {
        mutableStateOf("")
    }

    var totalSavings by remember {
        mutableStateOf(0)
    }

    LaunchedEffect(Unit) {
        totalSavings = savingsDao.getTotalSavings() ?: 0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Savings Management",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = memberName,
            onValueChange = {
                memberName = it
            },
            label = {
                Text("Enter Member Name")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = savingsAmount,
            onValueChange = {
                savingsAmount = it
            },
            label = {
                Text("Enter Savings Amount")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val savings = Savings(
                    memberName = memberName,
                    amount = savingsAmount.toInt()
                )

                CoroutineScope(Dispatchers.IO).launch {
                    savingsDao.insertSavings(savings)

                    totalSavings = savingsDao.getTotalSavings() ?: 0
                }
                CoroutineScope(Dispatchers.IO).launch {
                    savingsDao.insertSavings(savings)

                    totalSavings = savingsDao.getTotalSavings() ?: 0
                }

                Toast.makeText(
                    context,
                    "Savings Added Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                memberName = ""
                savingsAmount = ""
            }
        ) {
            Text(text = "Save Savings")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Total Savings",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "₹$totalSavings",
                    fontSize = 28.sp
                )
            }
        }
    }
}
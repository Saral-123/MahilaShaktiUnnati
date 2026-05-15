package com.example.MahilaShaktiUnnati.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.MahilaShaktiUnnati.database.AppDatabase
import com.example.MahilaShaktiUnnati.model.Loan
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import android.widget.Toast

@Composable
fun LoanScreen() {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val loanDao = db.loanDao()

    var memberName by remember {
        mutableStateOf("")
    }

    var loanAmount by remember {
        mutableStateOf("")
    }

    var interest by remember {
        mutableStateOf("")
    }

    var status by remember {
        mutableStateOf("Pending")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Loan Tracker",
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
            value = loanAmount,
            onValueChange = {
                loanAmount = it
            },
            label = {
                Text("Enter Loan Amount")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = interest,
            onValueChange = {
                interest = it
            },
            label = {
                Text("Enter Interest")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val loan = Loan(
                    memberName = memberName,
                    loanAmount = loanAmount.toInt(),
                    interest = interest.toInt(),
                    status = status
                )

                CoroutineScope(Dispatchers.IO).launch {
                    loanDao.insertLoan(loan)
                }
                Toast.makeText(
                    context,
                    "Loan Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                memberName = ""
                loanAmount = ""
                interest = ""
            }
        ) {
            Text(text = "Save Loan")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Loan Status",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = status,
                    fontSize = 26.sp
                )
            }
        }
    }
}
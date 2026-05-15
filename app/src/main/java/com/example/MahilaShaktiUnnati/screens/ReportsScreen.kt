package com.example.MahilaShaktiUnnati.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.MahilaShaktiUnnati.database.AppDatabase
import kotlinx.coroutines.delay

@Composable
fun ReportsScreen() {
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)

    val memberDao = db.memberDao()
    val savingsDao = db.savingsDao()
    val loanDao = db.loanDao()

    var totalMembers by remember {
        mutableStateOf(0)
    }

    var totalSavings by remember {
        mutableStateOf(0)
    }

    var totalLoans by remember {
        mutableStateOf(0)
    }

    var paidLoans by remember {
        mutableStateOf(0)
    }

    var pendingLoans by remember {
        mutableStateOf(0)
    }

    LaunchedEffect(Unit) {

        while (true) {

            totalMembers = memberDao.getAllMembers().size

            totalSavings = savingsDao.getTotalSavings() ?: 0

            val loans = loanDao.getAllLoans()

            totalLoans = loans.size

            paidLoans = loans.count {
                it.status == "Paid"
            }

            pendingLoans = loans.count {
                it.status == "Pending"
            }

            delay(1000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Reports",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Total Members",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$totalMembers",
                    fontSize = 28.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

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

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Active Loans",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$totalLoans",
                    fontSize = 28.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Paid Loans",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$paidLoans",
                    fontSize = 28.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Pending Loans",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$pendingLoans",
                    fontSize = 28.sp
                )
            }
        }
    }
}

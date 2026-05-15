package com.example.MahilaShaktiUnnati.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.MahilaShaktiUnnati.database.AppDatabase
import com.example.MahilaShaktiUnnati.model.Loan
import androidx.compose.material3.Button
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.room.Delete

@Composable
fun LoanListScreen() {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val loanDao = db.loanDao()

    var loanList by remember {
        mutableStateOf(listOf<Loan>())
    }

    LaunchedEffect(Unit) {
        loanList = loanDao.getAllLoans()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Loan Records",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(loanList) { loan ->
                val scope = rememberCoroutineScope()

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(text = "Member: ${loan.memberName}")

                        Text(text = "Loan Amount: ₹${loan.loanAmount}")

                        Text(text = "Interest: ₹${loan.interest}")

                        Text(text = "Status: ${loan.status}")

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {

                                val updatedLoan = loan.copy(
                                    status = "Paid"
                                )

                                scope.launch(Dispatchers.IO) {

                                    loanDao.updateLoan(updatedLoan)

                                    loanList = loanDao.getAllLoans()
                                }
                            }
                        ) {
                            Text(text = "Mark as Paid")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {

                                scope.launch(Dispatchers.IO) {

                                    loanDao.deleteLoan(loan)

                                    loanList = loanDao.getAllLoans()
                                }
                            }
                        ) {
                            Text(text = "Delete Loan")
                        }
                    }
                }
            }
        }
    }
}
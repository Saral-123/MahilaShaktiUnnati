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
import com.example.MahilaShaktiUnnati.model.Member
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextField

@Composable
fun MemberListScreen() {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val memberDao = db.memberDao()

    var memberList by remember {
        mutableStateOf(listOf<Member>())
    }
    var searchText by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        memberList = memberDao.getAllMembers()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Saved Members",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            label = {
                Text("Search Member")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(
                memberList.filter {
                    it.name.contains(searchText, ignoreCase = true)
                }
            ) { member ->
                var editedPhone by remember {
                    mutableStateOf(member.phone)
                }

                var editedOccupation by remember {
                    mutableStateOf(member.occupation)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(text = "Name: ${member.name}")
                        Text(text = "Phone: ${member.phone}")
                        Text(text = "Occupation: ${member.occupation}")
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = editedPhone,
                            onValueChange = {
                                editedPhone = it
                            },
                            label = {
                                Text("Edit Phone")
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = editedOccupation,
                            onValueChange = {
                                editedOccupation = it
                            },
                            label = {
                                Text("Edit Occupation")
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        val scope = rememberCoroutineScope()

                        Button(
                            onClick = {

                                scope.launch(Dispatchers.IO) {
                                    memberDao.deleteMember(member)

                                    memberList = memberDao.getAllMembers()
                                }
                            }
                        ) {
                            Text(text = "Delete")
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {

                                val updatedMember = member.copy(
                                    phone = editedPhone,
                                    occupation = editedOccupation
                                )

                                scope.launch(Dispatchers.IO) {

                                    memberDao.updateMember(updatedMember)

                                    memberList = memberDao.getAllMembers()
                                }
                            }
                        ) {
                            Text(text = "Edit")
                        }
                    }
                }
            }
        }
    }
}
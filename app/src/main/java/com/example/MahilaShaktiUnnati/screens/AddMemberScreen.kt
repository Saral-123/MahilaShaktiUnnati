package com.example.MahilaShaktiUnnati.screens
import android.app.DatePickerDialog
import java.util.Calendar
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.MahilaShaktiUnnati.database.AppDatabase
import com.example.MahilaShaktiUnnati.model.Member
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun AddMemberScreen() {

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var gender by remember {
        mutableStateOf("Female")
    }
    var occupation by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var joiningDate by remember { mutableStateOf("") }


    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val memberDao = db.memberDao()


    var savedName by remember { mutableStateOf("") }
    var savedAge by remember { mutableStateOf("") }
    var savedPhone by remember { mutableStateOf("") }
    var savedGender by remember { mutableStateOf("") }
    var savedOccupation by remember { mutableStateOf("") }
    var savedAddress by remember { mutableStateOf("") }
    var savedJoiningDate by remember { mutableStateOf("") }
    val calendar = Calendar.getInstance()

    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    val datePickerDialog = DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->

            joiningDate =
                "$selectedDay/${selectedMonth + 1}/$selectedYear"
        },
        year,
        month,
        day
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Mahila Shakti Unnati",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Women Empowerment Registration System"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter Member Name") }
        )

        Spacer(modifier = Modifier.height(16.dp))


        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Enter Age") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Enter Phone Number") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = occupation,
            onValueChange = { occupation = it },
            label = { Text("Enter Occupation") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Enter Address") }
        )
        Button(
            onClick = {
                datePickerDialog.show()
            }
        ) {

            Text(
                text = if (joiningDate.isEmpty())
                    "Select Joining Date"
                else
                    joiningDate
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(16.dp))



        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.padding(top = 8.dp),
            onClick = {
                if (
                    name.isEmpty() ||
                    age.isEmpty() ||
                    phone.isEmpty() ||
                    occupation.isEmpty() ||
                    address.isEmpty() ||
                    joiningDate.isEmpty()
                ) {

                    Toast.makeText(
                        context,
                        "Please Fill All Fields",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@Button
                }



                val member = Member(
                    name = name,
                    age = age,
                    phone = phone,
                    gender = gender,
                    occupation = occupation,
                    address = address,
                    joiningDate = joiningDate
                )

                CoroutineScope(Dispatchers.IO).launch {
                    memberDao.insertMember(member)
                }
                Toast.makeText(
                    context,
                    "Member Added Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                savedName = name
                savedAge = age
                savedPhone = phone
                savedGender = gender
                savedOccupation = occupation
                savedAddress = address
                savedJoiningDate = joiningDate

                name = ""
                age = ""
                phone = ""
                gender = "Female"
                occupation = ""
                address = ""
                joiningDate = ""

            }
        ) {
            Text("Save Member")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Saved Member:")

        Text(text = "Name: $savedName")

        Text(text = "Age: $savedAge")

        Text(text = "Phone: $savedPhone")

        Text(text = "Gender: $savedGender")

        Text(text = "Occupation: $savedOccupation")

        Text(text = "Address: $savedAddress")

        Text(text = "Joining Date: $savedJoiningDate")
    }
}
package com.myhaki.myhaki.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.myhaki.myhaki.R
import com.myhaki.myhaki.model.DetaineeResponse
import com.myhaki.myhaki.viewmodel.LocalDetaineeViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BioScreen(
    navController: NavController,
    currentRegistrationStep: Int,
    registrationStepTitles: List<String>
) {
    val viewModel = LocalDetaineeViewModel.current
    val formState = viewModel.formState.collectAsState().value

    val detaineeForm = formState.detaineeForm


    var langExpanded by remember { mutableStateOf(false) }
    val languageOptions = listOf("Eng", "Kisw")


    val selectedLanguage = viewModel.selectedLanguage
    val detaineeId by viewModel.createdDetaineeId.collectAsState()


    val strings = if (selectedLanguage == "Eng") mapOf(
        "title" to "Detainee Information",
        "firstName" to "First Name",
        "lastName" to "Last Name",
        "gender" to "Gender",
        "female" to "Female",
        "male" to "Male",
        "dateOfBirth" to "Date of birth (DD/MM/YYYY)",
        "idNumber" to "ID Number",
        "phoneNumber" to "Phone Number",
        "relationToApplicant" to "Relation to applicant",
        "next" to "Next"
    ) else mapOf(
        "title" to "Habari za Mfungwa",
        "firstName" to "Jina la Kwanza",
        "lastName" to "Jina la Mwisho",
        "gender" to "Jinsia",
        "female" to "Kike",
        "male" to "Kiume",
        "dateOfBirth" to "Tarehe ya kuzaliwa (DD/MM/YYYY)",
        "idNumber" to "Nambari ya kitambulisho",
        "phoneNumber" to "Nambari ya simu",
        "relationToApplicant" to "Uhusiano na mwombaji",
        "next" to "Ifuatayo"
    )


    var first_name by remember { mutableStateOf(detaineeForm.firstName) }
    var last_name by remember { mutableStateOf(detaineeForm.lastName) }
    var selectedGender by remember { mutableStateOf(detaineeForm.gender) }
    var dateOfBirth by remember { mutableStateOf(detaineeForm.dateOfBirth) }
    var idNumber by remember { mutableStateOf(detaineeForm.idNumber) }
    var phoneNumber by remember { mutableStateOf(detaineeForm.phoneNumber) }
    var relationToApplicant by remember { mutableStateOf(detaineeForm.relationToApplicant) }


    var showDatePickerDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()


    if (showDatePickerDialog) {
        DatePickerDialog(
            onDismissRequest = { showDatePickerDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDatePickerDialog = false
                        datePickerState.selectedDateMillis?.let { millis ->
                            val selectedCalendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                            selectedCalendar.timeInMillis = millis
                            val localCalendar = Calendar.getInstance()
                            localCalendar.time = selectedCalendar.time
                            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                            val formattedDate = sdf.format(localCalendar.time)
                            dateOfBirth = formattedDate
                        }
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePickerDialog = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }


    LaunchedEffect(detaineeId) {
        if (!detaineeId.isNullOrEmpty()) {
            navController.navigate("case?detaineeId=$detaineeId")
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Spacer(modifier = Modifier.height(40.dp))


        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.outline_arrow_back_black),
                contentDescription = "back to home",
                modifier = Modifier
                    .size(32.dp)
                    .align(Alignment.CenterStart)
                    .clickable {
                        navController.navigate("home_route")
                    }
            )


            Text(
                text = strings["title"] ?: "Detainee Information",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.align(Alignment.Center)
            )


            ExposedDropdownMenuBox(
                expanded = langExpanded,
                onExpandedChange = { langExpanded = !langExpanded },
                modifier = Modifier.align(Alignment.CenterEnd).offset(0.dp, -60.dp),
            ) {
                Button(
                    onClick = { langExpanded = !langExpanded },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF660000),
                        contentColor = Color.White
                    )
                ) {
                    Text(selectedLanguage)
                    Icon(
                        imageVector = Icons.Filled.ArrowDropDown,
                        contentDescription = null
                    )
                }
                ExposedDropdownMenu(
                    expanded = langExpanded,
                    onDismissRequest = { langExpanded = false }
                ) {
                    languageOptions.forEach { lang ->
                        DropdownMenuItem(
                            text = { Text(lang) },
                            onClick = {
                                viewModel.updateSelectedLanguage(lang)
                                langExpanded = false
                            }
                        )
                    }
                }
            }
        }


        StepIndicator(
            steps = registrationStepTitles,
            currentStep = currentRegistrationStep
        )


        OutlinedTextField(
            value = first_name,
            onValueChange = { first_name = it },
            label = { Text(strings["firstName"] ?: "First Name") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = last_name,
            onValueChange = { last_name = it },
            label = { Text(strings["lastName"] ?: "Last Name") },
            modifier = Modifier.fillMaxWidth()
        )


        Text(strings["gender"] ?: "Gender")
        Row {
            Row(
                modifier = Modifier.selectable(
                    selected = selectedGender == "female",
                    onClick = { selectedGender = "female" }
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedGender == "female",
                    onClick = { selectedGender = "female" },
                    modifier = Modifier.size(32.dp),
                    colors = RadioButtonDefaults.colors(
                        selectedColor = Color(0xFF660000)
                    )
                )
                Text(strings["female"] ?: "female")
            }
            Spacer(modifier = Modifier.width(100.dp))
            Row(
                modifier = Modifier.selectable(
                    selected = selectedGender == "male",
                    onClick = { selectedGender = "male" }
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedGender == "male",
                    onClick = { selectedGender = "male" },
                    modifier = Modifier.size(32.dp),
                    colors = RadioButtonDefaults.colors(
                        selectedColor = Color(0xFF660000)
                    )
                )
                Text(strings["male"] ?: "male")
            }
        }


        OutlinedTextField(
            value = dateOfBirth,
            onValueChange = { dateOfBirth = it },
            label = { Text(strings["dateOfBirth"] ?: "Date of birth (DD/MM/YYYY)") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { showDatePickerDialog = true }) {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "Select Date",
                        tint = Color(0xFF660000)
                    )
                }
            }
        )


        OutlinedTextField(
            value = idNumber,
            onValueChange = { idNumber = it },
            label = { Text(strings["idNumber"] ?: "ID Number") },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text(strings["phoneNumber"] ?: "Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )


        var expanded by remember { mutableStateOf(false) }
        val options = listOf("family", "others")


        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = relationToApplicant,
                onValueChange = { },
                label = { Text(strings["relationToApplicant"] ?: "Relation to applicant") },
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )


            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { selectionOption ->
                    DropdownMenuItem(
                        text = { Text(selectionOption) },
                        onClick = {
                            relationToApplicant = selectionOption
                            expanded = false
                        }
                    )
                }
            }
        }


        Spacer(modifier = Modifier.weight(1f))


        Button(
            onClick = {
                viewModel.updateBioData(
                    first_name, last_name, selectedGender, dateOfBirth,
                    idNumber, phoneNumber, relationToApplicant
                )
                viewModel.submitDetainee{ detaineeId ->
                    val numericId = (detaineeId as? DetaineeResponse)?.detaineeId?.toString() ?: detaineeId
                    navController.navigate("case?detaineeId=$detaineeId")
                }
            },

            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
                .align(Alignment.CenterHorizontally),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF660000)
            )
        ) {
            Text(
                text = strings["next"] ?: "Next",
                fontSize = 20.sp
            )
        }

    }
}

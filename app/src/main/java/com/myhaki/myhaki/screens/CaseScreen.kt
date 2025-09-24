package com.myhaki.myhaki.screens


import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.viewmodel.DetaineeViewModel
import com.myhaki.myhaki.viewmodel.LocalDetaineeViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaseScreen(
    detaineeId: String,
    onBack: () -> Unit,
    onNext: () -> Unit,
    currentRegistrationStep: Int,
    registrationStepTitles: List<String>
) {
    val viewModel = LocalDetaineeViewModel.current
    LaunchedEffect(detaineeId) {
        if (detaineeId.isNotBlank()) {
            val numericId = detaineeId.substringAfter("detaineeId=").substringBefore(")").toIntOrNull()?.toString()
            if (numericId != null) {
                viewModel.setDetaineeId(numericId)
                Log.d("CASE_SCREEN", "Extracted and saved numeric ID: $numericId")
            } else {
                Log.e("CASE_SCREEN", " Failed to extract ID from: $detaineeId")
            }
        }
    }
    val selectedLanguage = viewModel.selectedLanguage


    val strings = if (selectedLanguage == "Eng") mapOf(
        "title" to "Case Details",
        "legalIssueLabel" to "Briefly describe your legal issue",
        "issueDateLabel" to "When did the issue arise",
        "policeStationLabel" to "Police station",
        "trialDateLabel" to "Trial date",
        "next" to "Next"
    ) else mapOf(
        "title" to "Maelezo ya Kesi",
        "legalIssueLabel" to "Eleza kwa kifupi suala lako la kisheria",
        "issueDateLabel" to "Tatizo lilitokea lini",
        "policeStationLabel" to "Kituo cha polisi",
        "trialDateLabel" to "Tarehe ya kesi",
        "next" to "Ifuatayo"
    )


    val formState = viewModel.formState.collectAsState().value


    var legalIssue by remember { mutableStateOf(formState.caseForm.caseDescription) }
    var issueDate by remember { mutableStateOf(formState.caseForm.dateOfOffense) }
    var policeStation by remember { mutableStateOf(formState.caseForm.policeStation) }
    var trialDate by remember { mutableStateOf(formState.caseForm.trialDate) }




    var datePickerFor by remember { mutableStateOf<String?>(null) }
    val datePickerState = rememberDatePickerState()


    if (datePickerFor != null) {
        DatePickerDialog(
            onDismissRequest = { datePickerFor = null },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val selectedCalendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                        selectedCalendar.timeInMillis = millis
                        val localCalendar = Calendar.getInstance()
                        localCalendar.time = selectedCalendar.time
                        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                        val formattedDate = sdf.format(localCalendar.time)




                        when (datePickerFor) {
                            "issue" -> issueDate = formattedDate
                            "trial" -> trialDate = formattedDate
                        }
                    }
                    datePickerFor = null
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { datePickerFor = null }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(25.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Spacer(modifier = Modifier.width(70.dp))
            Text(
                text = strings["title"] ?: "Case Details",
                style = MaterialTheme.typography.headlineSmall
            )
        }


        StepIndicator(
            steps = registrationStepTitles,
            currentStep = currentRegistrationStep
        )


        OutlinedTextField(
            value = legalIssue,
            onValueChange = { legalIssue = it },
            label = { Text(strings["legalIssueLabel"] ?: "Briefly describe your legal issue") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            maxLines = 4
        )


        OutlinedTextField(
            value = issueDate,
            onValueChange = { issueDate = it },
            label = { Text(strings["issueDateLabel"] ?: "When did the issue arise") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { datePickerFor = "issue" }) {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "Select Issue Date",
                        tint = Color(0xFF660000)
                    )
                }
            }
        )


        OutlinedTextField(
            value = policeStation,
            onValueChange = { policeStation = it },
            label = { Text(strings["policeStationLabel"] ?: "Police station") },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = trialDate,
            onValueChange = { trialDate = it },
            label = { Text(strings["trialDateLabel"] ?: "Trial date") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { datePickerFor = "trial" }) {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "Select Trial Date",
                        tint = Color(0xFF660000)
                    )
                }
            }
        )


        Spacer(modifier = Modifier.weight(1f))


        Button(
            onClick = {
                viewModel.updateCaseDetails(legalIssue, issueDate, policeStation, trialDate)
                onNext()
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

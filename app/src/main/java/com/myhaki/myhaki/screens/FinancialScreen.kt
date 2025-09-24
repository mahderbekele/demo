package com.myhaki.myhaki.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.viewmodel.DetaineeViewModel
import com.myhaki.myhaki.viewmodel.LocalDetaineeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinancialScreen(
    onSubmit: () -> Unit,
    onBack: () -> Unit,
    currentRegistrationStep: Int,
    registrationStepTitles: List<String>
) {
    val viewModel = LocalDetaineeViewModel.current

    val selectedLanguage = viewModel.selectedLanguage
    val strings = if (selectedLanguage == "Eng") mapOf(
        "title" to "Financial Information",
        "monthlyIncome" to "Monthly income",
        "incomeSource" to "Source(s) of income",
        "dependents" to "Dependents (if any)",
        "yes" to "Yes",
        "no" to "No",
        "describe" to "Describe",
        "confirmText" to "By sending this form I confirm that this information is true to the best of my knowledge.",
        "submit" to "Submit"
    ) else mapOf(
        "title" to "Habari za Fedha",
        "monthlyIncome" to "Mapato ya mwezi",
        "incomeSource" to "Chanzo cha mapato",
        "dependents" to "Wategemezi (ikiwa ipo)",
        "yes" to "Ndiyo",
        "no" to "Hapana",
        "describe" to "Eleza",
        "confirmText" to "Kwa kutuma fomu hii ninathibitisha kuwa taarifa hizi ni kweli kwa kadri ninavyojua.",
        "submit" to "Tuma"
    )

    val formState = viewModel.formState.collectAsState().value

    var monthlyIncome by remember { mutableStateOf(formState.caseForm.monthlyIncome) }
    var incomeSource by remember { mutableStateOf(formState.caseForm.incomeSource ?: "") }
    var hasDependents by remember { mutableStateOf(formState.caseForm.dependents != null && formState.caseForm.dependents.isNotEmpty())
    }
    var dependentsDescription by remember { mutableStateOf(formState.caseForm.dependentsDescription) }
    var confirmationChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = strings["title"] ?: "Financial Information",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.offset(20.dp, 0.dp)
            )
        }

        StepIndicator(
            steps = registrationStepTitles,
            currentStep = currentRegistrationStep
        )

        var incomeExpanded by remember { mutableStateOf(false) }
        val incomeOptions = listOf( "less_than_30000", "greater_than_30000")

        ExposedDropdownMenuBox(
            expanded = incomeExpanded,
            onExpandedChange = { incomeExpanded = !incomeExpanded }
        ) {
            OutlinedTextField(
                value = monthlyIncome,
                onValueChange = {},
                readOnly = true,
                label = { Text(strings["monthlyIncome"] ?: "Monthly income") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = incomeExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = incomeExpanded,
                onDismissRequest = { incomeExpanded = false }
            ) {
                incomeOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            monthlyIncome = option
                            incomeExpanded = false
                        }
                    )
                }
            }
        }

        var sourceExpanded by remember { mutableStateOf(false) }
        val sourceOptions = listOf("formal", "informal")

        ExposedDropdownMenuBox(
            expanded = sourceExpanded,
            onExpandedChange = { sourceExpanded = !sourceExpanded }
        ) {
            OutlinedTextField(
                value = incomeSource,
                onValueChange = {},
                readOnly = true,
                label = { Text(strings["incomeSource"] ?: "Source(s) of income") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sourceExpanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = sourceExpanded,
                onDismissRequest = { sourceExpanded = false }
            ) {
                sourceOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            incomeSource = option
                            sourceExpanded = false
                        }
                    )
                }
            }
        }

        Text(strings["dependents"] ?: "Dependents (if any)")

        Row {
            Row(
                modifier = Modifier.selectable(
                    selected = hasDependents == false,
                    onClick = {
                        hasDependents = false
                        dependentsDescription = ""
                        viewModel.updateIncomeInfo(
                            monthlyIncome = monthlyIncome,
                            incomeSource = incomeSource,
                            hasDependents = false,
                            dependentsDescription = ""
                        )
                    }
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = hasDependents == false,
                    onClick = {
                        hasDependents = false
                        dependentsDescription = ""
                        viewModel.updateIncomeInfo(
                            monthlyIncome = monthlyIncome,
                            incomeSource = incomeSource,
                            hasDependents = false,
                            dependentsDescription = ""
                        )
                    },
                    modifier = Modifier.size(32.dp),
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF660000))
                )
                Text(strings["no"] ?: "No")
            }
            Spacer(Modifier.width(16.dp))
            Row(
                modifier = Modifier.selectable(
                    selected = hasDependents,
                    onClick = {
                        hasDependents = true
                        viewModel.updateIncomeInfo(
                            monthlyIncome = monthlyIncome,
                            incomeSource = incomeSource,
                            hasDependents = true,
                            dependentsDescription = dependentsDescription
                        )
                    }
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = hasDependents,
                    onClick = {
                        hasDependents = true
                        viewModel.updateIncomeInfo(
                            monthlyIncome = monthlyIncome,
                            incomeSource = incomeSource,
                            hasDependents = true,
                            dependentsDescription = dependentsDescription
                        )
                    },
                    modifier = Modifier.size(32.dp),
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF660000))
                )
                Text(strings["yes"] ?: "Yes")
            }
        }

        OutlinedTextField(
            value = dependentsDescription,
            onValueChange = {
                dependentsDescription = it
                viewModel.updateIncomeInfo(
                    monthlyIncome = monthlyIncome,
                    incomeSource = incomeSource,
                    hasDependents = hasDependents,
                    dependentsDescription = dependentsDescription
                )
            },
            label = { Text(strings["describe"] ?: "Describe dependents") },
            modifier = Modifier.fillMaxWidth().height(100.dp),
            maxLines = 3,
            enabled = hasDependents,
            isError = hasDependents && dependentsDescription.isBlank()
        )
        if (hasDependents && dependentsDescription.isBlank()) {
            Text(
                text = "Description is required",
                color = Color.Red,
                fontSize = 12.sp
            )
        }
        Spacer(Modifier.height(200.dp))

        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = confirmationChecked,
                onCheckedChange = { confirmationChecked = it }
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = strings["confirmText"] ?: "By sending this form I confirm that this information is true to the best of my knowledge.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.offset(15.dp, 0.dp)
            )
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                viewModel.updateIncomeInfo(
                    monthlyIncome,
                    incomeSource,
                    hasDependents,
                    dependentsDescription,

                )
                viewModel.submitCase()
                onSubmit()
            },
            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
                .align(Alignment.CenterHorizontally),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF660000)
            ),
            enabled = confirmationChecked
        ) {
            Text(
                text = strings["submit"] ?: "Submit",
                fontSize = 20.sp
            )
        }
    }
}











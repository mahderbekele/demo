package com.myhaki.myhaki.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myhaki.haki.repository.CaseRepository
import com.myhaki.haki.repository.DetaineeRepository
import com.myhaki.myhaki.model.DetaineeResponse
import com.myhaki.myhaki.model.FormState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetaineeViewModel(
    private val detaineeRepository: DetaineeRepository,
    private val caseRepository: CaseRepository
) : ViewModel() {

    private val _formState = MutableStateFlow(FormState())
    val formState: StateFlow<FormState> = _formState.asStateFlow()

    private val _createdDetaineeId = MutableStateFlow<String?>(null)
    val createdDetaineeId: StateFlow<String?> = _createdDetaineeId.asStateFlow()

    var selectedLanguage by mutableStateOf("Eng")
        private set

    fun updateSelectedLanguage(lang: String) {
        selectedLanguage = lang
    }

    fun updateBioData(
        firstName: String,
        lastName: String,
        gender: String,
        dateOfBirth: String,
        idNumber: String,
        phoneNumber: String,
        relationToApplicant: String
    ) {
        _formState.update { currentState ->
            currentState.copy(
                detaineeForm = currentState.detaineeForm.copy(
                    firstName = firstName,
                    lastName = lastName,
                    gender = gender,
                    dateOfBirth = dateOfBirth,
                    idNumber = idNumber,
                    phoneNumber = phoneNumber,
                    relationToApplicant = relationToApplicant
                )
            )
        }
        saveDraft()
    }

    fun updateCaseDetails(
        legalIssue: String,
        issueDate: String,
        policeStation: String,
        trialDate: String
    ) {
        _formState.update { currentState ->
            currentState.copy(
                caseForm = currentState.caseForm.copy(
                    caseDescription = legalIssue,
                    dateOfOffense = issueDate,
                    policeStation = policeStation,
                    trialDate = trialDate
                )
            )
        }
    }

    fun updateIncomeInfo(
        monthlyIncome: String,
        incomeSource: String,
        hasDependents: Boolean,
        dependentsDescription: String
    ) {
        val dependentsMap = if (hasDependents && dependentsDescription.isNotBlank()) {
            mapOf(
                "count" to 1,
                "description" to dependentsDescription.trim()
            )
        } else {
            null
        }

        _formState.update {
            it.copy(caseForm = it.caseForm.copy(
                monthlyIncome = monthlyIncome,
                incomeSource = incomeSource,
                dependents = dependentsMap
            ))
        }
    }
    private fun saveDraft() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                detaineeRepository.saveDraftForm(_formState.value.detaineeForm)
            } catch (e: Exception) {
                Log.e("DetaineeViewModel", "Error saving draft", e)
            }
        }
    }

    fun submitDetainee(onSuccess: (String) -> Unit = {}) {
        viewModelScope.launch {
            Log.d("DetaineeViewModel", "Attempting to submit detainee")
            _formState.update { it.copy(isLoading = true, submissionError = null) }
            try {
                val detaineeForm = _formState.value.detaineeForm

                val detaineeResult = withContext(Dispatchers.IO) {
                    detaineeRepository.submitDetaineeForm(detaineeForm)
                }

                if (detaineeResult.isSuccess) {
                    val response = detaineeResult.getOrNull()
                        ?: throw Exception("No detainee ID in response")
                    val actualId = response.detaineeId.toString()
                    _createdDetaineeId.value = actualId
                    _formState.update { it.copy(isLoading = false) }
                    Log.d("DetaineeViewModel", "Stored numeric ID: $actualId")
                    onSuccess(actualId)
                }  else {
                    Log.e("DetaineeViewModel", "Detainee submission failed: ${detaineeResult.exceptionOrNull()?.message}")
                    _formState.update {
                        it.copy(
                            isLoading = false,
                            submissionError = detaineeResult.exceptionOrNull()?.message
                                ?: "Detainee submission failed"
                        )
                    }
                }
            } catch (e: Exception) {
                Log.e("DetaineeViewModel", "Error during detainee submission", e)
                _formState.update {
                    it.copy(isLoading = false, submissionError = e.message ?: "Error")
                }
            }
        }
    }

    fun setDetaineeId(id: String) {
        _createdDetaineeId.value = id
    }
//    private val _userId = MutableStateFlow<Int?>(null)
//    val userId: StateFlow<Int?> = _userId.asStateFlow()
//
//    fun setUserId(id: Int) {
//        _userId.value = id
//    }

    fun submitCase(onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            Log.d("DetaineeViewModel", "Attempting to submit case")
            _formState.update { it.copy(isLoading = true, submissionError = null) }
            try {
                val detaineeId = _createdDetaineeId.value?.toIntOrNull()
                Log.d("DetaineeViewModel", "Detainee ID for case submission: $detaineeId")
                if (detaineeId == null) {
                    Log.e("DetaineeViewModel", "No detainee ID found!")
                    _formState.update {
                        it.copy(
                            isLoading = false,
                            submissionError = "No detainee ID"
                        )
                    }
                    return@launch
                }

                val caseForm = _formState.value.caseForm.copy(detaineeId = detaineeId,
//                    userId = _userId.value
                )
                Log.d("DetaineeViewModel", "Submitting case form: $caseForm")
                val caseResult = withContext(Dispatchers.IO) {
                    caseRepository.submitCaseForm(caseForm)
                }

                if (caseResult.isSuccess) {
                    Log.d("DetaineeViewModel", "Case submission successful!")
                    _formState.update { it.copy(isSubmitted = true, isLoading = false) }
                    onSuccess()
                } else {
                    Log.e("DetaineeViewModel", "Case submission failed: ${caseResult.exceptionOrNull()?.message}")
                    _formState.update {
                        it.copy(
                            isSubmitted = false,
                            isLoading = false,
                            submissionError = caseResult.exceptionOrNull()?.message
                                ?: "Case submission failed"
                        )
                    }
                }
            } catch (e: Exception) {
                Log.e("DetaineeViewModel", "Exception during case submission", e)
                _formState.update {
                    it.copy(
                        isSubmitted = false,
                        isLoading = false,
                        submissionError = e.message ?: "Exception occurred"
                    )
                }
            }
        }
    }
}


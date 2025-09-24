package com.myhaki.myhaki.model


import com.google.gson.annotations.SerializedName


data class DetaineeForm(
    @SerializedName("first_name")
    val firstName: String = "",


    @SerializedName("last_name")
    val lastName: String = "",


    @SerializedName("id_number")
    val idNumber: String = "",


    @SerializedName("gender")
    val gender: String = "",


    @SerializedName("date_of_birth")
    val dateOfBirth: String = "",


    @SerializedName("relation_to_applicant")
    val relationToApplicant: String = "",


    @SerializedName("phone_number")
    val phoneNumber: String = ""
)




data class CaseForm(
    @SerializedName("detainee") val detaineeId: Int? = null,
    @SerializedName("case_description")
    val caseDescription: String = "",
    @SerializedName("date_of_offense")
    val dateOfOffense: String = "",
    @SerializedName("trial_date")
    val trialDate: String = "",
    @SerializedName("police_station")
    val policeStation: String = "",
    @SerializedName("income_source")
    val incomeSource: String? = null,
    @SerializedName("monthly_income")
    val monthlyIncome: String = "",
    val dependents: Map<String, Any?>? = null,
    val dependentsDescription: String = "",
//    @SerializedName("user") val userId: Int? = null
)






data class FormState(
    val currentStep: Int = 0,
    val detaineeForm: DetaineeForm = DetaineeForm(),
    val caseForm: CaseForm = CaseForm(),
    val isLoading: Boolean = false,
    val isSubmitted: Boolean = false,
    val submissionError: String? = null
)


data class DetaineeResponse(
    @SerializedName("detainee_id")
    val detaineeId: Int
)

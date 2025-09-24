
package com.myhaki.myhaki.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.myhaki.haki.repository.CaseRepository
import com.myhaki.haki.repository.DetaineeRepository

class DetaineeViewModelFactory(
    private val detaineeRepository: DetaineeRepository,
    private val caseRepository: CaseRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetaineeViewModel::class.java)) {
            return DetaineeViewModel(detaineeRepository, caseRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

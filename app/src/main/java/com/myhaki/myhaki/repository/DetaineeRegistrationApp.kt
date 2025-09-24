package com.myhaki.myhaki.repository

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.myhaki.haki.repository.CaseRepository
import com.myhaki.haki.repository.DetaineeRepository
import com.myhaki.myhaki.api.RetrofitClient
import com.myhaki.myhaki.screens.BioScreen
import com.myhaki.myhaki.screens.CaseScreen
import com.myhaki.myhaki.screens.FinancialScreen
import com.myhaki.myhaki.screens.SuccessScreen
import com.myhaki.myhaki.viewmodel.DetaineeViewModel
import com.myhaki.myhaki.viewmodel.DetaineeViewModelFactory
import com.myhaki.myhaki.viewmodel.LocalDetaineeViewModel

@Composable
fun DetaineeRegistrationApp() {
    val detaineeApiService = RetrofitClient.detaineeApiService
    val caseApiService = RetrofitClient.caseApiService

    val detaineeRepository = DetaineeRepository(detaineeApiService)
    val caseRepository = CaseRepository(caseApiService)

    val navController = rememberNavController()
    val registrationSteps = listOf("Bio", "Case", "Capital")

    val detaineeViewModel: DetaineeViewModel = viewModel(
        factory = DetaineeViewModelFactory(detaineeRepository, caseRepository)
    )

    CompositionLocalProvider(LocalDetaineeViewModel provides detaineeViewModel) {
        NavHost(
            navController = navController,
            startDestination = "bio"
        ) {
            composable("bio") {
                BioScreen(
                    navController = navController,
                    currentRegistrationStep = 0,
                    registrationStepTitles = registrationSteps
                )
            }

            composable(
                route = "case?detaineeId={detaineeId}",
                arguments = listOf(navArgument("detaineeId") { type = NavType.StringType; defaultValue = "" })
            ) { backStackEntry ->
                val detaineeId = backStackEntry.arguments?.getString("detaineeId") ?: ""
                CaseScreen(
                    detaineeId = detaineeId,
                    onNext = { navController.navigate("financial") },
                    onBack = { navController.popBackStack() },
                    currentRegistrationStep = 1,
                    registrationStepTitles = registrationSteps
                )
            }
            composable("financial") {
                FinancialScreen(
                    onSubmit = { navController.navigate("success") },
                    onBack = { navController.navigate("case?detaineeId={detaineeId}") },
                    currentRegistrationStep = 2,
                    registrationStepTitles = registrationSteps
                )
            }
            composable("success") {
                SuccessScreen(navController = navController)
            }
        }
    }
}




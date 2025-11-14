package com.lopez.sofia.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lopez.sofia.screens.ListadoAssetsScreen
import com.lopez.sofia.screens.PerfilAssetsScreen
import com.lopez.sofia.viewModel.PerfilAssetsViewModel
import com.lopez.sofia.viewmodel.AssetsViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "assets_list",
        modifier = modifier
    ) {
        // Pantalla de listado de assets
        composable("assets_list") {
            val viewModel: AssetsViewModel = viewModel()
            val state = viewModel.state.collectAsStateWithLifecycle()

            ListadoAssetsScreen(
                state = state.value,
                onAssetClick = { id ->
                    navController.navigate("asset_profile/$id")
                },
                onSaveOfflineClick = {
                    viewModel.saveOffline()
                },
                onRefreshClick = {
                    viewModel.loadAssets()
                }
            )
        }

        // Pantalla de perfil de un asset
        composable(
            route = "asset_profile/{id}",
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val assetId = backStackEntry.arguments?.getString("id") ?: ""

            val viewModel: PerfilAssetsViewModel = viewModel()
            val state = viewModel.state.collectAsStateWithLifecycle()

                 LaunchedEffect(key1 = assetId) {
                viewModel.loadAsset(assetId)
            }

            PerfilAssetsScreen(
                state = state.value,
                onNavigateBack = { navController.popBackStack() },
                onRetry = { viewModel.loadAsset(assetId) }
            )
        }
    }
}

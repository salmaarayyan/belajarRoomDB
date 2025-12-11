package com.example.belajarucp2.view.uicontroller
//petaNavigasi untuk mengatur navigasi antar halaman
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.belajarucp2.view.DetailPenontonScreen
import com.example.belajarucp2.view.EditPenontonScreen
import com.example.belajarucp2.view.EntryPenontonScreen
import com.example.belajarucp2.view.HomeScreen
import com.example.belajarucp2.view.SplashScreen
import com.example.belajarucp2.view.route.DestinasiDetailPenonton
import com.example.belajarucp2.view.route.DestinasiEditPenonton
import com.example.belajarucp2.view.route.DestinasiEntry
import com.example.belajarucp2.view.route.DestinasiHome

@Composable
fun PenontonApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "splash", // Ubah start ke splash
        modifier = modifier
    ) {
        // Splash Screen
        composable("splash") {
            SplashScreen(
                onMasukButtonClicked = {
                    navController.navigate(DestinasiHome.route) {
                        // Hapus splash dari back stack
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        // Home Screen
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = {
                    navController.navigate("${DestinasiDetailPenonton.route}/${it}")
                }
            )
        }

        // Entry Screen (Tambah Penonton)
        composable(DestinasiEntry.route) {
            EntryPenontonScreen(
                navigateBack = { navController.popBackStack() }
            )
        }

        // Detail Screen
        composable(
            route = DestinasiDetailPenonton.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetailPenonton.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            DetailPenontonScreen(
                navigateToEditItem = {
                    navController.navigate("${DestinasiEditPenonton.route}/$it")
                },
                navigateBack = { navController.popBackStack(DestinasiHome.route, inclusive = false) }
            )
        }

        // Edit Screen
        composable(
            route = DestinasiEditPenonton.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEditPenonton.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            EditPenontonScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
package com.wiridsalafiyah.clcs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.wiridsalafiyah.clcs.ui.screen.FiturDalamPengembanganScreen
import com.wiridsalafiyah.clcs.ui.screen.HomeScreen
import com.wiridsalafiyah.clcs.ui.screen.RotibPdfScreen
import com.wiridsalafiyah.clcs.ui.screen.KumpulanDoaScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.wiridsalafiyah.clcs.ui.theme.WiridSalafiyahTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            WiridSalafiyahTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavHost(navController)
                }
            }
        }
    }
}

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(
                onItemClick = { key ->
                    when (key) {

                        "rotib_al_haddad" ->
                            navController.navigate("pdf/rotib_al_haddad.pdf")

                        "surah_yasin" ->
                            navController.navigate("pdf/surah_yasin.pdf")

                        "tahlil" ->
                            navController.navigate("pdf/tahlil.pdf")

                        "wirdul_lathif" ->
                            navController.navigate("pdf/wirdul_lathif.pdf")

                        "wirid_subuh" ->
                            navController.navigate("pdf/wirid_subuh.pdf")

                        "shalawat_nariyah" ->
                            navController.navigate("pdf/shalawat_nariyah.pdf")

                        "istighosah" ->
                            navController.navigate("pdf/istighosah.pdf")

                        "hisb_nashr" ->
                            navController.navigate("pdf/hisb_nashr.pdf")
                        
                        "kumpulan_doa" ->
                            navController.navigate("kumpulan_doa")

                        else ->
                            navController.navigate("fitur_dalam_pengembangan")
                    }
                }
            )
        }

        // 🔥 Route dinamis untuk semua PDF
        composable("pdf/{fileName}") { backStackEntry ->
            val fileName =
                backStackEntry.arguments?.getString("fileName") ?: ""

            RotibPdfScreen(pdfName = fileName)
        }

        composable("fitur_dalam_pengembangan") {
            FiturDalamPengembanganScreen()
        }

        composable("kumpulan_doa") {
            KumpulanDoaScreen { _ ->
                navController.navigate("fitur_dalam_pengembangan")
            }
        }
    }
}

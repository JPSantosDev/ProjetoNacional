package br.senai.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.senai.myapplication.ui.screens.HomeScreen
import br.senai.myapplication.ui.theme.MyApplicationTheme
import br.senai.myapplication.ui.util.DrawerContent
import kotlinx.coroutines.launch
import kotlin.system.exitProcess

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                val snackbarHostState = remember { SnackbarHostState() }
                AppDrawer(navController,snackbarHostState)

            }
        }
    }
}


@Composable
fun AppDrawer(
    navController: NavHostController,
    snackbarHostState: SnackbarHostState,

    ){
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    NavHost(navController = navController, startDestination = "home") {

        composable("home"){
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    DrawerContent() { route->
                        scope.launch { drawerState.close() }
                        if (route == "sair") exitProcess(0)
                        else navController.navigate(route)
                    }
                }
            ){
                HomeScreen(
                    onClickDrawer = {scope.launch { drawerState.open()}},
                    snackbarHostState = snackbarHostState
                )
            }
        }
        composable("quiz"){

        }
        composable("genius"){

        }
        composable("memo"){

        }

    }



}
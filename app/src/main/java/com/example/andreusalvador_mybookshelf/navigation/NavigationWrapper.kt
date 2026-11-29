package com.example.andreusalvador_mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.andreusalvador_mybookshelf.navigation.Routes.*
import com.example.andreusalvador_mybookshelf.screens.DetailScreen
import com.example.andreusalvador_mybookshelf.screens.HomeScreen

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Home)
    val volverAtras = {
        if(backStack.size > 1){
            backStack.removeAt(backStack.lastIndex)
        }
    }

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<Home> {
                HomeScreen(
                    navToDetail = {backStack.add(Detail(
                        nombre = it
                    ))}
                )
            }

            entry<Detail> {
                DetailScreen(
                    onBack = { volverAtras() },
                    nombre = it.nombre
                )
            }
        }

    )
}

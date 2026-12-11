package com.example.andreusalvador_mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.andreusalvador_mybookshelf.data.repository.LocalBooksRepository
import com.example.andreusalvador_mybookshelf.navigation.Routes.*
import com.example.andreusalvador_mybookshelf.screens.addedit.AddEditScreen
import com.example.andreusalvador_mybookshelf.screens.login.LoginScreen
import com.example.andreusalvador_mybookshelf.screens.home.HomeScreen
import com.example.andreusalvador_mybookshelf.screens.home.HomeViewModel
import com.example.andreusalvador_mybookshelf.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Login> {
                LoginScreen(
                    loginViewModel = LoginViewModel(),
                    goToHome = {backStack.add(Home(
                        userName = it
                    ))}
                )
            }

            entry<Home> {
                HomeScreen(
                    homeViewModel = HomeViewModel(repository = LocalBooksRepository()),
                    userName = it.userName,
                    onBack = { backStack.removeAt(backStack.lastIndex)},
                    goToAddScreen = { backStack.add(AddEdit) },
                    goToEditScreen = { backStack.add(AddEdit) }
                )
            }
            entry<AddEdit> {
                AddEditScreen()
            }
        }

    )
}

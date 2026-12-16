package com.example.andreusalvador_mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.andreusalvador_mybookshelf.data.repository.LocalBooksRepository
import com.example.andreusalvador_mybookshelf.domain.model.Book
import com.example.andreusalvador_mybookshelf.navigation.Routes.*
import com.example.andreusalvador_mybookshelf.screens.addedit.AddEditScreen
import com.example.andreusalvador_mybookshelf.screens.addedit.AddEditViewModel
import com.example.andreusalvador_mybookshelf.screens.login.LoginScreen
import com.example.andreusalvador_mybookshelf.screens.home.HomeScreen
import com.example.andreusalvador_mybookshelf.screens.home.HomeViewModel
import com.example.andreusalvador_mybookshelf.screens.login.LoginViewModel
import kotlinx.coroutines.NonCancellable.key

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Home("paco"))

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
                    goToAddScreen = { backStack.add(AddEdit(Book())) },
                    goToEditScreen = { backStack.add(AddEdit()) }
                )
            }
            entry<AddEdit> { key ->
                AddEditScreen(AddEditViewModel(key.book))
            }
        }

    )
}

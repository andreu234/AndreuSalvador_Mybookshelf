package com.example.andreusalvador_mybookshelf.screens.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation3.runtime.NavKey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel,
    userName: String,
    onBack: () -> NavKey,
    goToAddScreen: () -> Unit,
    goToEditScreen: () -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    val bookList = homeViewModel.bookList.observeAsState(listOf())
    val contentIndex = homeViewModel.contentIndex.observeAsState(0)
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            HomeTopBar(
                scrollBehavior = scrollBehavior,
                user = getNameCleared(userName),
                onBack = onBack,
                goToEditScreen = goToEditScreen
            )
        },
        bottomBar = {
            HomeNavigationBar(contentIndex.value) {
                homeViewModel.onContentIndexChange(it)
            } },
        floatingActionButton = { HomeAddBookFAB(goToAddScreen) },
        floatingActionButtonPosition = FabPosition.End
    ) { innerPadding ->
        HomeContent(innerPadding, bookList.value)
    }
}
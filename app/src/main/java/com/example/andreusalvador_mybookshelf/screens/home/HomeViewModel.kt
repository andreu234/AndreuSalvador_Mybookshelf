package com.example.andreusalvador_mybookshelf.screens.home

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.andreusalvador_mybookshelf.domain.model.Book
import com.example.andreusalvador_mybookshelf.domain.repository.BooksRepository

class HomeViewModel(private val repository: BooksRepository): ViewModel() {

    private val _bookListFull = MutableLiveData<List<Book>>()
    private val _bookList = MutableLiveData<List<Book>>()
    private val _contextIndex = MutableLiveData<Int>()

    val bookList: LiveData<List<Book>> = _bookList
    val contentIndex: LiveData<Int> = _contextIndex

    init {
        _bookListFull.value = repository.getAllBooks()
        _bookList.value = _bookListFull.value?.let {
            filterBookList(it, 0)
        }
    }

    fun onContentIndexChange(index:Int){
        _contextIndex.value = index
        _bookList.value = _bookListFull.value?.let {
            filterBookList(it, index)
        }
    }


}
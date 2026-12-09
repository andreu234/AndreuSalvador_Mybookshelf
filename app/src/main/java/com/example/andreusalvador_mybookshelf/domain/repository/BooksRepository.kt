package com.example.andreusalvador_mybookshelf.domain.repository

import com.example.andreusalvador_mybookshelf.domain.model.Book

interface BooksRepository {
    fun getAllBooks(): List<Book>
}
package kr.ac.kumoh.s2025111356.w26w12_jpa_book.repository

import kr.ac.kumoh.s2025111356.w26w12_jpa_book.domain.Book
import java.util.*

interface BookRepository {
    fun save(book: Book): Book
    fun findById(id: UUID): Book?
    fun findAll(): List<Book>
    fun findAllByUserId(userId: UUID): List<Book>
    fun deleteById(id: UUID): Boolean
}
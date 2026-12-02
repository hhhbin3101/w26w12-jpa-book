package kr.ac.kumoh.s2025111356.w26w12_jpa_book.repository

import kr.ac.kumoh.s2025111356.w26w12_jpa_book.domain.Book
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository
import java.util.*
import java.util.concurrent.ConcurrentHashMap

@Repository
@Profile("memory")
class MemoryBookRepository : BookRepository {
    private val store = ConcurrentHashMap<UUID, Book>()

    override fun save(book: Book): Book {
        store[book.id] = book
        return book
    }

    override fun findById(id: UUID): Book? = store[id]

    override fun findAll(): List<Book> =
        store.values.sortedByDescending { it.createdAt }

    override fun findAllByUserId(userId: UUID): List<Book> =
        store.values
            .filter { it.userId == userId }
            .sortedByDescending { it.createdAt }

    override fun deleteById(id: UUID): Boolean =
        store.remove(id) != null
}
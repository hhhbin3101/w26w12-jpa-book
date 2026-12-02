package kr.ac.kumoh.s2025111356.w26w12_jpa_book.repository

import kr.ac.kumoh.s2025111356.w26w12_jpa_book.domain.Book
import org.springframework.context.annotation.Profile
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

interface SpringDataBookRepository : JpaRepository<Book, UUID> {
    fun findAllByOrderByCreatedAtDesc(): List<Book>
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<Book>
}

@Repository
@Profile("h2", "supabase")
class JpaBookRepository(
    private val jpaRepository: SpringDataBookRepository
) : BookRepository {
    override fun save(book: Book): Book =
        jpaRepository.save(book)

    override fun findById(id: UUID): Book? =
        jpaRepository.findById(id).orElse(null)

    override fun findAll(): List<Book> =
        jpaRepository.findAllByOrderByCreatedAtDesc()

    override fun findAllByUserId(userId: UUID): List<Book> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun deleteById(id: UUID): Boolean {
        if (!jpaRepository.existsById(id)) return false
        jpaRepository.deleteById(id)
        return true
    }
}
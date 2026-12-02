package kr.ac.kumoh.s2025111356.w26w12_jpa_book.service

import kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto.BookResponse
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto.CreateBookRequest
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto.UpdateBookRequest
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.repository.BookRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class BookService(
    private val bookRepository: BookRepository
) {
    @Transactional
    fun createBook(request: CreateBookRequest): BookResponse {
        val saved = bookRepository.save(request.toEntity())
        return BookResponse.from(saved)
    }

    fun getBook(id: UUID): BookResponse {
        val book = bookRepository.findById(id)
            ?: throw NoSuchElementException("해당 ID의 독서 기록을 찾을 수 없습니다: $id")
        return BookResponse.from(book)
    }

    fun getAllBooks(): List<BookResponse> =
        bookRepository.findAll().map(BookResponse::from)

    @Transactional
    fun updateBook(id: UUID, request: UpdateBookRequest): BookResponse {
        val existing = bookRepository.findById(id)
            ?: throw NoSuchElementException("해당 ID의 독서 기록을 찾을 수 없습니다: $id")

        existing.title = request.title
        existing.author = request.author
        existing.rating = request.rating
        existing.quote = request.quote
        existing.review = request.review
        existing.imageUrl = request.imageUrl

        return BookResponse.from(bookRepository.save(existing))
    }

    @Transactional
    fun deleteBook(id: UUID) {
        if (!bookRepository.deleteById(id)) {
            throw NoSuchElementException("삭제할 독서 기록을 찾을 수 없습니다: $id")
        }
    }
}
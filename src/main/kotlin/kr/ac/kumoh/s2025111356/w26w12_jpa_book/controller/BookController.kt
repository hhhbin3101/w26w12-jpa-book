package kr.ac.kumoh.s2025111356.w26w12_jpa_book.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto.BookResponse
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto.CreateBookRequest
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto.UpdateBookRequest
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.service.BookService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@CrossOrigin(origins = ["http://localhost:5173"])
@Tag(name = "Books", description = "독서 기록 및 인용구 관리 API")
@RestController
@RequestMapping("/api/v1/books")
class BookController(
    private val bookService: BookService
) {
    @Operation(summary = "독서 기록 등록")
    @PostMapping
    fun createBook(
        @Valid @RequestBody request: CreateBookRequest
    ): ResponseEntity<BookResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(request))

    @Operation(summary = "독서 기록 조회")
    @GetMapping("/{id}")
    fun getBook(@PathVariable id: UUID): ResponseEntity<BookResponse> =
        ResponseEntity.ok(bookService.getBook(id))

    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllBooks(): ResponseEntity<List<BookResponse>> =
        ResponseEntity.ok(bookService.getAllBooks())

    @Operation(summary = "독서 기록 수정")
    @PutMapping("/{id}")
    fun updateBook(
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateBookRequest
    ): ResponseEntity<BookResponse> =
        ResponseEntity.ok(bookService.updateBook(id, request))

    @Operation(summary = "독서 기록 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteBook(@PathVariable id: UUID) {
        bookService.deleteBook(id)
    }
}
package kr.ac.kumoh.s2025111356.w26w12_jpa_book.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.domain.Book
import java.time.OffsetDateTime
import java.util.*

@Schema(description = "독서 기록 생성 요청")
data class CreateBookRequest(
    @field:Schema(description = "작성자 ID", example = "4fc56a37-1f5a-452a-ba5f-4b95d0c2efc3")
    val userId: UUID,

    @field:NotBlank(message = "제목은 필수입니다.")
    @field:Schema(description = "책 제목", example = "소년이 온다")
    val title: String,

    @field:NotBlank(message = "저자는 필수입니다.")
    @field:Schema(description = "저자명", example = "한강")
    val author: String,

    @field:Min(1) @field:Max(5)
    @field:Schema(description = "평점 (1~5)", example = "5")
    val rating: Int,

    @field:NotBlank(message = "인용구는 필수입니다.")
    @field:Schema(description = "인상 깊은 인용구", example = "네가 죽은 뒤 장례식을 치르지 못해, 내 삶이 장례식이 되었다.")
    val quote: String,

    @field:Schema(description = "짧은 감상 메모 (선택)", example = "역사의 아픔과 인간의 존엄을 끝까지 응시하게 만드는 문장들.")
    val review: String? = null,

    @field:Schema(description = "책 표지 이미지 URL (선택)", example = "https://...")
    val imageUrl: String? = null
) {
    fun toEntity() = Book(
        userId = userId,
        title = title,
        author = author,
        rating = rating,
        quote = quote,
        review = review,
        imageUrl = imageUrl
    )
}

@Schema(description = "독서 기록 수정 요청")
data class UpdateBookRequest(
    @field:NotBlank(message = "제목은 필수입니다.")
    @field:Schema(example = "작별하지 않는다")
    val title: String,

    @field:NotBlank(message = "저자는 필수입니다.")
    @field:Schema(example = "한강")
    val author: String,

    @field:Min(1) @field:Max(5)
    @field:Schema(example = "5")
    val rating: Int,

    @field:NotBlank(message = "인용구는 필수입니다.")
    @field:Schema(example = "지극한 사랑에 대한 이야기였으면 좋겠다고 생각했다.")
    val quote: String,

    @field:Schema(example = "눈보라 속에서도 꺼지지 않는 기억의 온기를 따라가는 여정.")
    val review: String? = null,

    @field:Schema(description = "책 표지 이미지 URL (선택)")
    val imageUrl: String? = null
)

@Schema(description = "독서 기록 응답")
data class BookResponse(
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val title: String,
    val author: String,
    val rating: Int,
    val quote: String,
    val review: String?,
    val imageUrl: String?
) {
    companion object {
        fun from(book: Book) = BookResponse(
            id = book.id,
            createdAt = book.createdAt,
            userId = book.userId,
            title = book.title,
            author = book.author,
            rating = book.rating,
            quote = book.quote,
            review = book.review,
            imageUrl = book.imageUrl
        )
    }
}
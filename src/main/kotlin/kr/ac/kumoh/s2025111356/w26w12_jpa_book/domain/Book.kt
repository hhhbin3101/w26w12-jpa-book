package kr.ac.kumoh.s2025111356.w26w12_jpa_book.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "books")
class Book(
    @Id
    val id: UUID = UUID.randomUUID(),
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    val userId: UUID,
    var title: String,
    var author: String,
    var rating: Int,
    @Column(columnDefinition = "TEXT")
    var quote: String,
    @Column(columnDefinition = "TEXT")
    var review: String? = null,
    @Column(name = "image_url", columnDefinition = "TEXT")
    var imageUrl: String? = null
)
package kr.ac.kumoh.s2025111356.w26w12_jpa_book.config

import kr.ac.kumoh.s2025111356.w26w12_jpa_book.domain.Book
import kr.ac.kumoh.s2025111356.w26w12_jpa_book.repository.BookRepository
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import java.util.*

@Configuration
@Profile("memory", "h2")
class DataInitializer {
    @Bean
    fun initData(bookRepository: BookRepository) = ApplicationRunner {
        if (bookRepository.findAll().isNotEmpty()) return@ApplicationRunner

        val sampleUserId = UUID.fromString("4fc56a37-1f5a-452a-ba5f-4b95d0c2efc3")
        val initialBooks = listOf(
            Book(
                userId = sampleUserId,
                title = "소년이 온다",
                author = "한강",
                rating = 5,
                quote = "네가 죽은 뒤 장례식을 치르지 못해, 내 삶이 장례식이 되었다.",
                review = "역사의 아픔과 인간의 존엄을 끝까지 응시하게 만드는 묵직한 문장들."
            ),
            Book(
                userId = sampleUserId,
                title = "데미안",
                author = "헤르만 헤세",
                rating = 5,
                quote = "새는 알에서 나오려고 투쟁한다. 알은 세계이다. 태어나려는 자는 한 세계를 깨뜨려야 한다.",
                review = "스스로의 내면을 향해 걸어가는 모든 청춘의 통과 의례."
            ),
            Book(
                userId = sampleUserId,
                title = "모순",
                author = "양귀자",
                rating = 5,
                quote = "인생은 탐구하면서 살아가는 것이 아니라, 살아가면서 탐구하는 것이다.",
                review = "삶의 아이러니를 정면으로 마주하며 나만의 해답을 찾아가는 성장기."
            )
        )

        initialBooks.forEach { bookRepository.save(it) }
    }
}
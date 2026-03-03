package com.example.demo;

import com.example.demo.db.Book;
import com.example.demo.db.BookRepository;
import com.example.demo.google.GoogleBook;
import com.example.demo.google.GoogleBookService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest01 {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookRepository bookRepository;

    @MockitoBean
    private GoogleBookService googleBookService;

    @Test
    void shouldReturnAllBooks() throws Exception {

        Book book = new Book("g1", "Spring Boot", "John", 300);

        Mockito.when(bookRepository.findAll())
                .thenReturn(List.of(book));

        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Spring Boot"));
    }

    @Test
    void shouldSearchGoogleBooks() throws Exception {

        GoogleBook response =
                new GoogleBook("books#volumes", 1, List.of());

        Mockito.when(googleBookService.searchBooks("java", 10, 0))
                .thenReturn(response);

        mockMvc.perform(get("/google")
                        .param("q", "java")
                        .param("maxResults", "10")
                        .param("startIndex", "0"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldAddBookFromGoogle() throws Exception {

        GoogleBook.VolumeInfo volumeInfo =
                new GoogleBook.VolumeInfo(
                        "Clean Code",
                        List.of("Robert Martin"),
                        null, null, 400,
                        null, null, null,
                        null, null, null
                );

        GoogleBook.Item item =
                new GoogleBook.Item(
                        "g123",
                        null,
                        volumeInfo,
                        null
                );

        Mockito.when(googleBookService.getVolumeById("g123"))
                .thenReturn(item);

        Mockito.when(bookRepository.save(Mockito.any(Book.class)))
                .thenReturn(new Book("g123", "Clean Code", "Robert Martin", 400));

        mockMvc.perform(post("/books/g123"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Clean Code"));
    }

    @Test
    void shouldReturnBadRequestWhenGoogleBookNotFound() throws Exception {

        Mockito.when(googleBookService.getVolumeById("invalid"))
                .thenReturn(null);

        mockMvc.perform(post("/books/invalid"))
                .andExpect(status().isBadRequest());
    }
}
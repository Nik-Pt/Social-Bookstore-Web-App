package myy803.socialbookstore.controllers;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.RecommendationsDto;
import myy803.socialbookstore.services.BookRecommendationService;

class BookRecommendationControllerTest {

    @Mock
    private BookRecommendationService bookRecommendationService;

    @Mock
    private Model model;

    @InjectMocks
    private BookRecommendationController bookRecommendationController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testShowRecommendationsForm() {
        String viewName = bookRecommendationController.showRecommendationsForm(model);

        assertEquals("user/recommendation_form", viewName);
        verify(model).addAttribute(eq("recomDto"), any(RecommendationsDto.class));
    }

    @Test
    void testRecommend() {
        RecommendationsDto recomDto = new RecommendationsDto();
        recomDto.setSelectedStrategy("Favourite Categories");

        BookDto book1 = new BookDto();
        book1.setTitle("Recommended Book 1");
        book1.setAuthors("Author One");

        BookDto book2 = new BookDto();
        book2.setTitle("Recommended Book 2");
        book2.setAuthors("Author Two");

        List<BookDto> mockBooks = Arrays.asList(book1, book2);

        when(bookRecommendationService.recommendBooks(recomDto)).thenReturn(mockBooks);

        String viewName = bookRecommendationController.recommend(recomDto, model);

        assertEquals("user/search_results", viewName);
        verify(bookRecommendationService).recommendBooks(recomDto);
        verify(model).addAttribute("books", mockBooks);
    }
}

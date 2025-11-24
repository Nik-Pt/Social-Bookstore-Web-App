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
import myy803.socialbookstore.formsdata.SearchDto;
import myy803.socialbookstore.services.BookSearchService;

class BookSearchControllerTest {

    @Mock
    private BookSearchService bookSearchService;

    @Mock
    private Model model;

    @InjectMocks
    private BookSearchController bookSearchController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testShowSearchForm() {
        String viewName = bookSearchController.showSearchFrom(model);

        assertEquals("user/search_form", viewName);
        verify(model).addAttribute(eq("searchDto"), any(SearchDto.class));
    }

    @Test
    void testSearch() {
        SearchDto searchDto = new SearchDto();
        
        searchDto.setTitle("Some Book");
        searchDto.setAuthors("Author One");
        searchDto.setSelectedStrategy("Exact");

        BookDto book1 = new BookDto();
        book1.setTitle("Some Book");
        book1.setAuthors("Author One");
        BookDto book2 = new BookDto();
        book2.setTitle("Another Book");
        book2.setAuthors("Author Two");

        List<BookDto> mockBooks = Arrays.asList(book1, book2);

        when(bookSearchService.searchBooks(searchDto)).thenReturn(mockBooks);

        String viewName = bookSearchController.search(searchDto, model);

        assertEquals("user/search_results", viewName);
        verify(bookSearchService).searchBooks(searchDto);
        verify(model).addAttribute("books", mockBooks);
    }
}

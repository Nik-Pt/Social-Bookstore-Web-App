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

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.services.BookOfferService;
import myy803.socialbookstore.services.ProfileService;

class BookOfferControllerTest {

    @Mock
    private BookOfferService bookOfferService;

    @Mock
    private ProfileService profileService;

    @Mock
    private Model model;

    @InjectMocks
    private BookOfferController bookOfferController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testListBookOffers() {
        String username = "testUser";

        BookDto book1 = new BookDto();
        book1.setTitle("Book1");
        book1.setAuthors("Author1");
        book1.setCategory("Fantasy");

        BookDto book2 = new BookDto();
        book2.setTitle("Book2");
        book2.setAuthors("Author2");
        book2.setCategory("Mystery");

        List<BookDto> mockOffers = Arrays.asList(book1, book2);

        when(profileService.getCurrentUsername()).thenReturn(username);
        when(bookOfferService.getBookOffers(username)).thenReturn(mockOffers);

        String viewName = bookOfferController.listBookOffers(model);

        assertEquals("user/offers", viewName);
        verify(profileService).getCurrentUsername();
        verify(bookOfferService).getBookOffers(username);
        verify(model).addAttribute("offers", mockOffers);
    }
    
    @Test
    void testShowOfferForm() {
    	BookCategory category1 = new BookCategory();
        category1.setName("Fantasy");
        BookCategory category2 = new BookCategory();
        category2.setName("Mystery");
        
        List<BookCategory> mockCategories = Arrays.asList(category1, category2);

        when(bookOfferService.getAllBookCategories()).thenReturn(mockCategories);

        String viewName = bookOfferController.showOfferForm(model);

        assertEquals("user/offer-form", viewName);
        verify(bookOfferService).getAllBookCategories();
        verify(model).addAttribute("categories", mockCategories);
        verify(model).addAttribute(eq("offer"), any(BookDto.class));
    }

    @Test
    void testSaveOffer() {
        String username = "testUser";

        BookDto bookOfferDto = new BookDto();
        bookOfferDto.setTitle("Book1");
        bookOfferDto.setAuthors("Author1");
        bookOfferDto.setCategory("Mystery");

        when(profileService.getCurrentUsername()).thenReturn(username);

        String viewName = bookOfferController.saveOffer(bookOfferDto, model);

        assertEquals("redirect:/user/offers", viewName);
        verify(profileService).getCurrentUsername();
        verify(bookOfferService).saveBookOffer(username, bookOfferDto);
    }

    @Test
    void testDeleteBookOffer() {
        int bookId = 1;

        String viewName = bookOfferController.deleteBookOffer(bookId, model);

        assertEquals("redirect:/user/dashboard", viewName);
        verify(bookOfferService).deleteBookOffer(bookId);
    }
}

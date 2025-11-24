package myy803.socialbookstore.services;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import myy803.socialbookstore.datamodel.recomstrategies.RecommendationsFactory;
import myy803.socialbookstore.datamodel.recomstrategies.RecommendationsStrategy;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.RecommendationsDto;

class BookRecommendationServiceTest {

    @InjectMocks
    private BookRecommendationServiceImpl bookRecommendationService;

    @Mock
    private RecommendationsFactory recommendationsFactory;

    @Mock
    private ProfileService profileService;
    
    @Mock
    private BookOfferService bookOfferService;

    @Mock
    private BookRequestService bookRequestService;

    @Mock
    private RecommendationsStrategy recommendationsStrategy;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRecommendBooksWithAvailableBooks() {
        String username = "testUser";
        String strategy = "Favourite Categories";
        RecommendationsDto recomDto = new RecommendationsDto();
        recomDto.setSelectedStrategy(strategy);

        List<BookDto> recommendedBooks = new ArrayList<>();
        BookDto book1 = new BookDto();
        book1.setId(1);
        recommendedBooks.add(book1);

        BookDto book2 = new BookDto();
        book2.setId(2);
        recommendedBooks.add(book2);

        BookDto book3 = new BookDto();
        book3.setId(3);
        recommendedBooks.add(book3);

        List<BookDto> userOffers = new ArrayList<>();
        BookDto ownedBook = new BookDto();
        ownedBook.setId(1);
        userOffers.add(ownedBook);

        List<BookDto> userRequests = new ArrayList<>();
        BookDto requestedBook = new BookDto();
        requestedBook.setId(2);
        userRequests.add(requestedBook);

        when(profileService.getCurrentUsername()).thenReturn(username);
        when(recommendationsFactory.create(strategy)).thenReturn(recommendationsStrategy);
        when(recommendationsStrategy.recommend(username)).thenReturn(recommendedBooks);
        when(bookOfferService.getBookOffers(username)).thenReturn(userOffers);
        when(bookRequestService.getUserBookRequests(username)).thenReturn(userRequests);

        List<BookDto> result = bookRecommendationService.recommendBooks(recomDto);

        assertNotNull(result);
        assertEquals(1, result.size(), "Only one book should be recommended as it is not owned or requested by the user.");
        assertEquals(3, result.get(0).getId(), "The recommended book should have ID 3.");

        verify(recommendationsFactory).create(strategy);
        verify(recommendationsStrategy).recommend(username);
        verify(bookOfferService).getBookOffers(username);
        verify(bookRequestService).getUserBookRequests(username);
    }
}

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

import myy803.socialbookstore.datamodel.searchstrategies.SearchFactory;
import myy803.socialbookstore.datamodel.searchstrategies.SearchStrategy;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.SearchDto;
import myy803.socialbookstore.mappers.BookMapper;

class BookSearchServiceTest {

    @InjectMocks
    private BookSearchServiceImpl bookSearchService;

    @Mock
    private SearchFactory searchFactory;

    @Mock
    private BookMapper bookMapper;
    
    @Mock
    private ProfileService profileService;
    
    @Mock
    private BookOfferService bookOfferService;

    @Mock
    private BookRequestService bookRequestService;

    @Mock
    private SearchStrategy searchStrategy;

    @Mock
    private BookDto bookDto1, bookDto2;

    private SearchDto searchDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        bookDto1 = new BookDto();
        bookDto2 = new BookDto();
        
        searchDto = new SearchDto();
        searchDto.setSelectedStrategy("Exact");
    }

    @Test
    void testSearchBooksWithAvailableBooks() {
        String username = "testUser";
        String strategy = "Exact";
        SearchDto searchDto = new SearchDto();
        searchDto.setSelectedStrategy(strategy);

        ArrayList<BookDto> searchResults = new ArrayList<>();
        BookDto book1 = new BookDto();
        book1.setId(1);
        searchResults.add(book1);

        BookDto book2 = new BookDto();
        book2.setId(2);
        searchResults.add(book2);

        BookDto book3 = new BookDto();
        book3.setId(3);
        searchResults.add(book3);

        List<BookDto> userOffers = new ArrayList<>();
        BookDto ownedBook = new BookDto();
        ownedBook.setId(1);
        userOffers.add(ownedBook);

        List<BookDto> userRequests = new ArrayList<>();
        BookDto requestedBook = new BookDto();
        requestedBook.setId(2);
        userRequests.add(requestedBook);

        when(profileService.getCurrentUsername()).thenReturn(username);
        when(searchFactory.create(strategy)).thenReturn(searchStrategy);
        when(searchStrategy.search(searchDto, bookMapper)).thenReturn(searchResults);
        when(bookOfferService.getBookOffers(username)).thenReturn(userOffers);
        when(bookRequestService.getUserBookRequests(username)).thenReturn(userRequests);

        List<BookDto> result = bookSearchService.searchBooks(searchDto);

        assertNotNull(result);
        assertEquals(1, result.size(), "Only one book should be returned as it is not owned or requested by the user.");
        assertEquals(3, result.get(0).getId(), "The returned book should have ID 3.");

        verify(searchFactory).create(strategy);
        verify(searchStrategy).search(searchDto, bookMapper);
        verify(bookOfferService).getBookOffers(username);
        verify(bookRequestService).getUserBookRequests(username);
    }
}

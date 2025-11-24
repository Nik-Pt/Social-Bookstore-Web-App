package myy803.socialbookstore.services;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.mappers.BookAuthorMapper;
import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

class BookOfferServiceTest {

    @InjectMocks
    private BookOfferServiceImpl bookOfferService;

    @Mock
    private UserProfileMapper userProfileMapper;

    @Mock
    private BookCategoryMapper bookCategoryMapper;

    @Mock
    private BookAuthorMapper bookAuthorMapper;

    @Mock
    private BookMapper bookMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetBookOffers() {
        String username = "testUser";
        UserProfile mockUserProfile = mock(UserProfile.class);
        List<BookDto> mockBookDtos = new ArrayList<>();
        mockBookDtos.add(new BookDto());
        
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));
        when(mockUserProfile.buildBookOffersDtos()).thenReturn(mockBookDtos);

        List<BookDto> result = bookOfferService.getBookOffers(username);

        assertNotNull(result);
        assertEquals(mockBookDtos, result);
        verify(userProfileMapper).findById(username);
        verify(mockUserProfile).buildBookOffersDtos();
    }

    @Test
    void testSaveBookOffer() {
        String username = "testUser";
        BookDto mockBookDto = mock(BookDto.class);
        UserProfile mockUserProfile = mock(UserProfile.class);
        
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));
        when(mockBookDto.buildBookOffer(bookAuthorMapper, bookCategoryMapper)).thenReturn(null);

        bookOfferService.saveBookOffer(username, mockBookDto);

        verify(userProfileMapper).findById(username);
        verify(mockBookDto).buildBookOffer(bookAuthorMapper, bookCategoryMapper);
        verify(mockUserProfile).addBookOffer(null);
        verify(userProfileMapper).save(mockUserProfile);
    }

    @Test
    void testDeleteBookOffer() {
        int bookId = 123;
        bookOfferService.deleteBookOffer(bookId);

        verify(bookMapper).deleteById(bookId);
    }

    @Test
    void testGetAllBookCategories() {
        List<BookCategory> mockCategories = new ArrayList<>();
        mockCategories.add(new BookCategory());
        
        when(bookCategoryMapper.findAll()).thenReturn(mockCategories);
        List<BookCategory> result = bookOfferService.getAllBookCategories();

        assertNotNull(result);
        assertEquals(mockCategories, result);
        verify(bookCategoryMapper).findAll();
    }
}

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
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.services.BookRequestService;
import myy803.socialbookstore.services.ProfileService;

class BookRequestControllerTest {

    @Mock
    private ProfileService profileService;

    @Mock
    private BookRequestService bookRequestService;

    @Mock
    private Model model;

    @InjectMocks
    private BookRequestController bookRequestController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRequest() {
        int bookId = 1;
        String username = "testUser";
        when(profileService.getCurrentUsername()).thenReturn(username);

        String viewName = bookRequestController.request(bookId, model);

        assertEquals("redirect:/user/dashboard", viewName);
        verify(profileService).getCurrentUsername();
        verify(bookRequestService).requestBook(bookId, username);
    }

    @Test
    void testShowUserBookRequests() {
        String username = "testUser";
        BookDto book1 = new BookDto();
        book1.setTitle("Book1");
        book1.setAuthors("Author1");
        book1.setCategory("Fantasy");

        BookDto book2 = new BookDto();
        book2.setTitle("Book2");
        book2.setAuthors("Author2");
        book2.setCategory("Mystery");

        List<BookDto> mockRequests = Arrays.asList(book1, book2);

        when(profileService.getCurrentUsername()).thenReturn(username);
        when(bookRequestService.getUserBookRequests(username)).thenReturn(mockRequests);

        String viewName = bookRequestController.showUserBookRequests(model);

        assertEquals("/user/book_requests", viewName);
        verify(profileService).getCurrentUsername();
        verify(bookRequestService).getUserBookRequests(username);
        verify(model).addAttribute("requests", mockRequests);
    }

    @Test
    void testShowRequestingUsersForBookOffer() {
        int bookId = 1;
        UserProfileDto user1 = new UserProfileDto();
        user1.setUsername("user1");
        user1.setFullName("P Nick");
        user1.setAge(25);

        UserProfileDto user2 = new UserProfileDto();
        user2.setUsername("user2");
        user2.setFullName("Nick P");
        user2.setAge(30);

        List<UserProfileDto> requestingUsers = Arrays.asList(user1, user2);

        when(bookRequestService.getRequestingUsersForBookOffer(bookId)).thenReturn(requestingUsers);

        String viewName = bookRequestController.showRequestingUsersForBookOffer(bookId, model);

        assertEquals("/user/requesting_users", viewName);
        verify(bookRequestService).getRequestingUsersForBookOffer(bookId);
        verify(model).addAttribute("requesting_users", requestingUsers);
        verify(model).addAttribute("book_id", bookId);
    }

    @Test
    void testAcceptRequest() {
        int bookId = 1;
        String username = "user1";

        String viewName = bookRequestController.acceptRequest(username, bookId, model);

        assertEquals("redirect:/user/dashboard", viewName);
        verify(bookRequestService).selectUser(bookId, username);
    }

    @Test
    void testDeleteBookRequest() {
        int bookId = 1;
        String username = "testUser";

        when(profileService.getCurrentUsername()).thenReturn(username);

        String viewName = bookRequestController.deleteBookRequest(bookId, model);

        assertEquals("redirect:/user/dashboard", viewName);
        verify(profileService).getCurrentUsername();
        verify(bookRequestService).deleteBookRequest(bookId, username);
    }
}

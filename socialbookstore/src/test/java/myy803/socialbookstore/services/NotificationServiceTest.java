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

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

class NotificationServiceTest {

    @InjectMocks
    private NotificationServiceImpl notificationService;

    @Mock
    private BookMapper bookMapper;

    @Mock
    private UserProfileMapper userProfileMapper;

    @Mock
    private ProfileService profileService;

    @Mock
    private Book book;

    @Mock
    private UserProfileDto userProfileDto;

    @Mock
    private UserProfile userProfile;

    private String username = "testUser";
    private String currentUsername = "ownerUser";
    private int bookId = 1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        
        when(profileService.getCurrentUsername()).thenReturn(currentUsername);
        when(userProfileMapper.findById(username)).thenReturn(Optional.of(userProfile));
        when(userProfileMapper.findById(currentUsername)).thenReturn(Optional.of(userProfile));
        when(bookMapper.findById(bookId)).thenReturn(Optional.of(book));
        when(book.getTitle()).thenReturn("Sample Book Title");
        when(userProfile.getNotifications()).thenReturn(new ArrayList<>());
    }

    @Test
    void testHandleOwnerNotifications() {
    	String message = "You selected the user: " + username + ", to give him the book with title: " + book.getTitle() + ". The users fullname is: " + userProfile.getFullName();
        notificationService.handleOwnerNotifications(userProfileDto, message, bookId, username);

        verify(userProfileMapper).findById(currentUsername);
        verify(profileService).getCurrentUsername();
    }

    @Test
    void testHandleUserNotifications() {
        String message = "You have been selected to receive the following book: ";

        notificationService.handleUserNotifications(userProfileDto, message, bookId, username);

        verify(bookMapper).findById(bookId);
        verify(userProfileMapper).findById(username);
        verify(userProfile).setNotifications(anyList());
    }

    @Test
    void testLoadNotifications() {
        List<String> notifications = new ArrayList<>();
        notifications.add("Notification 1");
        notifications.add("Notification 2");
        notifications.add("Notification 3");

        when(userProfile.getNotifications()).thenReturn(notifications);

        List<String> result = notificationService.loadNotifications(username);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("Notification 1", result.get(result.size() - 1));
    }

    @Test
    void testUpdateNotifications() {
        List<String> notifications = new ArrayList<>();
        when(userProfile.getNotifications()).thenReturn(notifications);

        String newNotification = "New notification!";

        notificationService.updateNotifications(userProfile, newNotification);

        verify(userProfile).setNotifications(notifications);
        assertEquals(1, notifications.size());
        assertEquals(newNotification, notifications.get(0));
    }

    @Test
    void testLoadNotificationsWithNoNotifications() {
        when(userProfile.getNotifications()).thenReturn(null);

        List<String> result = notificationService.loadNotifications(username);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testLoadNotificationsWithMoreThanFive() {
        List<String> notifications = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            notifications.add("Notification " + i);
        }

        when(userProfile.getNotifications()).thenReturn(notifications);

        List<String> result = notificationService.loadNotifications(username);

        assertNotNull(result);
        assertEquals(9, result.size());
        assertEquals("Notification 2", result.get(result.size() - 1));
        assertEquals("Notification 10", result.get(0));
    }
}

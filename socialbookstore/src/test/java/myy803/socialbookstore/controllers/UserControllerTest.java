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

import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.services.NotificationService;
import myy803.socialbookstore.services.ProfileService;
import myy803.socialbookstore.services.UserService;

class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private BookCategoryMapper bookCategoryMapper;

    @Mock
    private ProfileService profileService;

    @Mock
    private NotificationService notificationService;

    @Mock
    private Model model;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetUserMainMenu() {
        String username = "testUser";
        List<String> notifications = Arrays.asList("Notification 1", "Notification 2");

        when(profileService.getCurrentUsername()).thenReturn(username);
        when(notificationService.loadNotifications(username)).thenReturn(notifications);
        
        String viewName = userController.getUserMainMenu(model);

        assertEquals("user/dashboard", viewName);
        verify(profileService).getCurrentUsername();
        verify(notificationService).loadNotifications(username);
        verify(model).addAttribute("notifications", notifications);
    }
}

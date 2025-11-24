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
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.services.ProfileService;
import myy803.socialbookstore.services.UserService;

class ProfileControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private ProfileService profileService;

    @Mock
    private Model model;

    @InjectMocks
    private ProfileController profileController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRetrieveProfile() {
        String username = "testUser";
        UserProfileDto mockProfile = new UserProfileDto("testUser", "Nick P", 30, "Author1,Author2",
                new String[]{"History", "Fantasy"});

        BookCategory category1 = new BookCategory();
        category1.setName("History");

        BookCategory category2 = new BookCategory();
        category2.setName("Fantasy");

        List<BookCategory> mockCategories = Arrays.asList(category1, category2);

        when(profileService.getCurrentUsername()).thenReturn(username);
        when(profileService.getUserProfile(username)).thenReturn(mockProfile);
        when(profileService.getAllBookCategories()).thenReturn(mockCategories);

        String viewName = profileController.retrieveProfile(model);

        assertEquals("user/profile", viewName);
        verify(profileService).getCurrentUsername();
        verify(profileService).getUserProfile(username);
        verify(profileService).getAllBookCategories();
        verify(model).addAttribute("profile", mockProfile);
        verify(model).addAttribute("categories", mockCategories);
    }

    @Test
    void testSaveProfile() {
        UserProfileDto userProfileDto = new UserProfileDto("testUser", "Nick P", 30, "Author1,Author2",
                new String[]{"History", "Fantasy"});

        String viewName = profileController.saveProfile(userProfileDto);
        
        assertEquals("user/dashboard", viewName);
        verify(profileService).saveUserProfile(userProfileDto);
    }
}

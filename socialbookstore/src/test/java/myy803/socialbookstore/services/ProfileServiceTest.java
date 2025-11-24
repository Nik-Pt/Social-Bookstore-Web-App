package myy803.socialbookstore.services;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.core.Authentication;
import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;
import myy803.socialbookstore.mappers.BookAuthorMapper;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProfileServiceTest {

    @InjectMocks
    private ProfileServiceImpl profileService;

    @Mock
    private UserProfileMapper userProfileMapper;

    @Mock
    private BookCategoryMapper bookCategoriesMapper;

    @Mock
    private BookAuthorMapper bookAuthorMapper;

    @Mock
    private Authentication authentication;

    @Mock
    private UserProfile userProfile;

    private String username = "testUser";

    @Test
    void testGetUserProfile() {
        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setUsername(username);
        UserProfile mockUserProfile = new UserProfile();
        mockUserProfile.setUsername(username);

        when(userProfileMapper.findById(username)).thenReturn(Optional.of(mockUserProfile));

        UserProfileDto result = profileService.getUserProfile(username);

        assertNotNull(result);
        assertEquals(username, result.getUsername());
    }

    @Test
    void testGetAllBookCategories() {
        BookCategory category = new BookCategory();
        category.setName("Fantasy");
        BookCategory category2 = new BookCategory();
        category2.setName("Mystery");

        List<BookCategory> categories = new ArrayList<>();
        categories.add(category);
        categories.add(category2);

        when(bookCategoriesMapper.findAll()).thenReturn(categories);

        List<BookCategory> result = profileService.getAllBookCategories();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Fantasy", result.get(0).getName());
    }
}

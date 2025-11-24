package myy803.socialbookstore.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.mappers.BookAuthorMapper;
import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

@Service
public class ProfileServiceImpl implements ProfileService{

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Autowired
    private BookCategoryMapper bookCategoriesMapper;
    
	@Autowired
	private BookAuthorMapper bookAuthorMapper;

    public UserProfileDto getUserProfile(String username) {
        Optional<UserProfile> optUserProfile = userProfileMapper.findById(username);
        UserProfileDto userProfileDto = new UserProfileDto();

        if (optUserProfile.isPresent()) {
            UserProfile userProfile = optUserProfile.get();
            userProfileDto = userProfile.buildProfileDto();
        } else {
            userProfileDto.setUsername(username);
        }

        return userProfileDto;
    }

    public void saveUserProfile(UserProfileDto userProfileDto) {
    	System.err.println(userProfileDto.toString());
    	
    	Optional<UserProfile> optUserProfile = userProfileMapper.findById(userProfileDto.getUsername());
		UserProfile userProfile = null;
		if(optUserProfile.isPresent())	
			userProfile = optUserProfile.get();
		else
			userProfile = new UserProfile();
		
		userProfileDto.buildUserProfile(userProfile, bookAuthorMapper, bookCategoriesMapper);
		
		userProfileMapper.save(userProfile);
    }

    public List<BookCategory> getAllBookCategories() {
        
    	return bookCategoriesMapper.findAll();
    }
    
    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        return authentication.getName();
    }
}
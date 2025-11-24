package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.formsdata.UserProfileDto;

public interface ProfileService {
	public UserProfileDto getUserProfile(String username);
	public void saveUserProfile(UserProfileDto userProfileDto);
	public List<BookCategory> getAllBookCategories();
	public String getCurrentUsername();
}

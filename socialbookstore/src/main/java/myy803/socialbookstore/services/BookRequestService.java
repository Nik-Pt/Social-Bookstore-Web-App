package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.UserProfileDto;

public interface BookRequestService {
	public void requestBook(int bookId, String username);
	public List<BookDto> getUserBookRequests(String username);
	public List<UserProfileDto> getRequestingUsersForBookOffer(int bookId);
	public void selectUser(int bookId, String username);
	public void deleteBookRequest(int bookid, String username);
	public UserProfile getUserProfileFromDto(UserProfileDto profile);
	public List<UserProfile> getUsersFromDtos(List<UserProfileDto> requestingUserDto, String username);
}

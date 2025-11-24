package myy803.socialbookstore.services;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

@Service
public class BookRequestServiceImpl implements BookRequestService {

	@Autowired
	private BookMapper bookMapper;
	
	@Autowired
	private UserProfileMapper userProfileMapper;
	
	@Autowired
	private NotificationService notificationService;
	
	@Override
	public void requestBook(int bookId, String username) {
		Optional<Book> requestedBook = bookMapper.findById(bookId);
		Optional<UserProfile> userProfile = userProfileMapper.findById(username);
		requestedBook.get().addRequestingUser(userProfile.get());
		
		bookMapper.save(requestedBook.get());
	
	}

	@Override
	public List<BookDto> getUserBookRequests(String username) {
		Optional<UserProfile> userProfile = userProfileMapper.findById(username);
		List<BookDto> requests = userProfile.get().buildBookRequestsDtos();
		
		return requests;
	}

	@Override
	public List<UserProfileDto> getRequestingUsersForBookOffer(int bookId) {
		Optional<Book> book = bookMapper.findById(bookId);
		List<UserProfileDto> requestingUsers = book.get().getRequestingUserProfileDtos();
		
		return requestingUsers;
	}

	@Override	
	public void selectUser(int bookId, String username) {
		List<UserProfileDto> requestingUserDtos = getRequestingUsersForBookOffer(bookId);
		String message = "";
		
		for (UserProfileDto profile : requestingUserDtos) {
			if (profile.getUsername().equals(username)) {
				message = "You have been selected to receive the following book: ";
				
				notificationService.handleOwnerNotifications(profile, message, bookId, username);
				userProfileMapper.save(getUserProfileFromDto(profile));
			}else {
				message = "The following book is no longer available: ";
				notificationService.handleUserNotifications(profile, message, bookId, profile.getUsername());
				userProfileMapper.save(getUserProfileFromDto(profile));
			}
		}
		
		bookMapper.flush();
		bookMapper.deleteById(bookId);
	}
	
	@Override
	public void deleteBookRequest(int bookId, String username) {
		List<UserProfileDto> requestingUserDtos = getRequestingUsersForBookOffer(bookId);
		List<UserProfile> requestingUsers = getUsersFromDtos(requestingUserDtos, username);
		
		Book book = bookMapper.findById(bookId).get();
		book.setRequestingUsers(requestingUsers);
		
		bookMapper.save(book);
	}
	
	@Override
	public UserProfile getUserProfileFromDto(UserProfileDto profile) {
	    Optional<UserProfile> optUserProfile = userProfileMapper.findById(profile.getUsername());
	    return optUserProfile.get();
	}
	
	@Override
	public List<UserProfile> getUsersFromDtos(List<UserProfileDto> requestingUserDtos, String username){
		List<UserProfile> requestingUsers = new ArrayList<>();
		
	    Iterator<UserProfileDto> iterator = requestingUserDtos.iterator();
	    while (iterator.hasNext()) {
	        UserProfileDto profile = iterator.next();
	        
	        if (profile.getUsername().equals(username)) {
	            iterator.remove();
	        } else {
	        	UserProfile userProfile = getUserProfileFromDto(profile);
	            requestingUsers.add(userProfile);
	        }
	    }
	    return requestingUsers;
	}
}

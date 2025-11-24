package myy803.socialbookstore.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.UserProfileDto;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

@Service
public class NotificationServiceImpl implements NotificationService {
	
	@Autowired
	private BookMapper bookMapper;
	
	@Autowired
	private UserProfileMapper userProfileMapper;
	
	@Autowired
	private ProfileService profileService;
	
	@Override
    public void handleOwnerNotifications(UserProfileDto profile, String message, int bookId, String username) {
        Book book = bookMapper.findById(bookId).get();
        UserProfile owner = userProfileMapper.findById(profileService.getCurrentUsername()).get();
        
        String notification = "You selected the user: " + username + ", to give him the book with title: " + book.getTitle() + ". The users fullname is: " + profile.getFullName();
        updateNotifications(owner, notification);
        
        handleUserNotifications(profile, message, bookId, username);
    }
    
    @Override
    public void handleUserNotifications(UserProfileDto profile, String message, int bookId, String username) {
        Book book = bookMapper.findById(bookId).get();
        UserProfile user = userProfileMapper.findById(username).get();
        
        message = message + book.getTitle();
        updateNotifications(user, message);
    }

    @Override
    public List<String> loadNotifications(String username) {
        Optional<UserProfile> profile = userProfileMapper.findById(username);
        UserProfile userProfile = profile.orElse(new UserProfile());
        
        List<String> notifications = userProfile.getNotifications();
        
        if (notifications == null) {
            notifications = new ArrayList<>();
        }
        Collections.reverse(notifications);
        if (notifications.size() > 5) {
            notifications = notifications.subList(0, notifications.size() - 1);
        }
        
        return notifications;
    }
    
    @Override
    public void updateNotifications(UserProfile userProfile, String notification) {
        List<String> notifications = userProfile.getNotifications();
        if (notifications == null) {
            notifications = new ArrayList<>();
        }
        
        if (notifications.size() > 5) {
            notifications = notifications.subList(0, notifications.size() - 1);
        }
        
        notifications.add(notification);
        userProfile.setNotifications(notifications);
    }
}

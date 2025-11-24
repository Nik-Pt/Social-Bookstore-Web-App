package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.UserProfileDto;

public interface NotificationService {
	public void handleOwnerNotifications(UserProfileDto profile, String message, int bookId, String username);
	public void handleUserNotifications(UserProfileDto profile, String message, int bookId, String username);
	public List<String> loadNotifications(String username);
	 public void updateNotifications(UserProfile userProfile, String newNotification);
}

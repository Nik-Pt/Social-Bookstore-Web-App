package myy803.socialbookstore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import myy803.socialbookstore.services.BookRequestService;
import myy803.socialbookstore.services.ProfileService;


@Controller
public class BookRequestController {

	@Autowired
	private ProfileService profileService;
	
	@Autowired
	private BookRequestService bookRequestService;
	
	@RequestMapping("user/request_book")
	public String request(@RequestParam("selected_book_id") int bookId, Model model) {
		String username = profileService.getCurrentUsername();
		bookRequestService.requestBook(bookId, username);
		
		return "redirect:/user/dashboard";
	}
	
	@RequestMapping("/user/requests")
	public String showUserBookRequests(Model model) {
		String username = profileService.getCurrentUsername();
		model.addAttribute("requests", bookRequestService.getUserBookRequests(username));
		
		return "/user/book_requests";
	}
	
	@RequestMapping("/user/book_requesting_users")
	public String showRequestingUsersForBookOffer(@RequestParam("selected_offer_id") int bookId, Model model) {
		model.addAttribute("requesting_users", bookRequestService.getRequestingUsersForBookOffer(bookId));
		model.addAttribute("book_id", bookId);
		
		return "/user/requesting_users";
	}
	
	@RequestMapping("/user/accept_request")
	public String acceptRequest(@RequestParam("selected_user") String username, @RequestParam("book_id") int bookId, Model model) {
		bookRequestService.selectUser(bookId, username);
		System.err.println("Selected user: " + username + " for book id: " + bookId);

		return "redirect:/user/dashboard";
	}
	
	@RequestMapping("/user/delete_book_request")
	public String deleteBookRequest(@RequestParam("selected_request_id") int bookId, Model model) {
		String username = profileService.getCurrentUsername();
		bookRequestService.deleteBookRequest(bookId, username);
		System.err.println("Delete Book Request for book id: " + bookId);

		return "redirect:/user/dashboard";
	}
	
}

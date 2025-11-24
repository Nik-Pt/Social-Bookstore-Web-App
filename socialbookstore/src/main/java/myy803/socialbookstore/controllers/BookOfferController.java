package myy803.socialbookstore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.services.BookOfferService;
import myy803.socialbookstore.services.ProfileService;


@Controller
public class BookOfferController {
	
	@Autowired
	private BookOfferService bookOfferService;
	
	@Autowired
	private ProfileService profileService;
	

	@RequestMapping("/user/offers")
	public String listBookOffers(Model model) {
		String username = profileService.getCurrentUsername();
		model.addAttribute("offers", bookOfferService.getBookOffers(username));
		
		return "user/offers";
	}
	
	@RequestMapping("/user/show_offer_form")
	public String showOfferForm(Model model) {
		model.addAttribute("categories", bookOfferService.getAllBookCategories());
		model.addAttribute("offer", new BookDto());
		
		return "user/offer-form";
	}
	
	@RequestMapping("/user/save_offer")
	public String saveOffer(@ModelAttribute("offer") BookDto BookOfferDto, Model model) {
		String username = profileService.getCurrentUsername();
		bookOfferService.saveBookOffer(username, BookOfferDto);
		
		return "redirect:/user/offers";
	}
	
	@RequestMapping("/user/delete_book_offer")
    public String deleteBookOffer(@RequestParam("selected_offer_id") int bookId, Model model) {
    	bookOfferService.deleteBookOffer(bookId);
    	System.err.println("Delete Book Offer for book id: " + bookId);

    	return "redirect:/user/dashboard";
    }
}

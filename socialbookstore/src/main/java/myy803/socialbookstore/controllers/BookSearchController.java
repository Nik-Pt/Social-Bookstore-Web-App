package myy803.socialbookstore.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.SearchDto;
import myy803.socialbookstore.services.BookSearchService;


@Controller
public class BookSearchController {
	
	@Autowired 
	private BookSearchService bookSearchService; 
	
	@RequestMapping("/user/search")
	public String showSearchFrom(Model model) {
		model.addAttribute("searchDto", new SearchDto());
		
		return "user/search_form";
	}
	
	@RequestMapping("/user/search_offer")
	public String search(@ModelAttribute("searchDto") SearchDto searchDto, Model model) {
		List<BookDto> bookDtos = bookSearchService.searchBooks(searchDto);
		model.addAttribute("books", bookDtos);
		
		return "user/search_results";
	}
	
}

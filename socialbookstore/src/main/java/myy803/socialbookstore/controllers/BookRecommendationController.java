package myy803.socialbookstore.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.RecommendationsDto;
import myy803.socialbookstore.services.BookRecommendationService;


@Controller
public class BookRecommendationController {
	
	@Autowired 
	private BookRecommendationService bookRecommendationService;
	
	@RequestMapping("/user/recom")
	public String showRecommendationsForm(Model model) {
		model.addAttribute("recomDto", new RecommendationsDto());
		
		return "user/recommendation_form";
	}
	
	@RequestMapping("/user/recommend_offers")
	public String recommend(@ModelAttribute("recomDto") RecommendationsDto recomDto, Model model){
		List<BookDto> bookDtos = bookRecommendationService.recommendBooks(recomDto);
		model.addAttribute("books", bookDtos);
		
		return "user/search_results";
	}
}

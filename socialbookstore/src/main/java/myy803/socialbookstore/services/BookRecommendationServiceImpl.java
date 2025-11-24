package myy803.socialbookstore.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.recomstrategies.RecommendationsFactory;
import myy803.socialbookstore.datamodel.recomstrategies.RecommendationsStrategy;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.RecommendationsDto;

@Service
public class BookRecommendationServiceImpl implements BookRecommendationService {

	@Autowired
	private RecommendationsFactory recommendationsFactory; 
	
	@Autowired
	private ProfileService profileService;
	
	@Autowired
	private BookOfferService bookOfferService;
	
	@Autowired 
	private BookRequestService bookRequestService;
	
	@Override
	public List<BookDto> recommendBooks(RecommendationsDto recomDto) {
		RecommendationsStrategy recommendationsStrategy = recommendationsFactory.create(recomDto.getSelectedStrategy());
		List<BookDto> recommendationResults = recommendationsStrategy.recommend(profileService.getCurrentUsername());
		
		return getBooksNotOwnedByTheUser(recommendationResults);
	}
	
	@Override 
	public List<BookDto> getBooksNotOwnedByTheUser(List<BookDto> books){
		List<BookDto> userOffers = bookOfferService.getBookOffers(profileService.getCurrentUsername());
		
		List<BookDto> filteredBooks = books.stream()
		        						.filter(book -> userOffers.stream().noneMatch(userBook -> userBook.getId() == (book.getId())))
		        						.collect(Collectors.toList());
		
		return getBooksNotRequestedByTheUser(filteredBooks);
	}
	
	@Override 
	public List<BookDto> getBooksNotRequestedByTheUser(List<BookDto> books){
		List<BookDto> userRequests = bookRequestService.getUserBookRequests(profileService.getCurrentUsername());
		
		return books.stream()
		        .filter(book -> userRequests.stream().noneMatch(userBook -> userBook.getId() == (book.getId())))
		        .collect(Collectors.toList());
	}

}

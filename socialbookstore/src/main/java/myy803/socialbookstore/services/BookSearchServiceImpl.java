package myy803.socialbookstore.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.socialbookstore.datamodel.searchstrategies.SearchFactory;
import myy803.socialbookstore.datamodel.searchstrategies.SearchStrategy;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.SearchDto;
import myy803.socialbookstore.mappers.BookMapper;

@Service
public class BookSearchServiceImpl implements BookSearchService{
	
	@Autowired
	private SearchFactory searchFactory;
	
	@Autowired 
	private BookMapper bookMapper;
	
	@Autowired
	private BookOfferService bookOfferService;
	
	@Autowired
	private BookRequestService bookRequestService;
	
	@Autowired
	private ProfileService profileService;

	@Override
	public List<BookDto> searchBooks(SearchDto searchDto) {
		SearchStrategy searchStrategy = searchFactory.create(searchDto.getSelectedStrategy());
		List<BookDto> searchResults = searchStrategy.search(searchDto, bookMapper);
		
		return getBooksNotOwnedByTheUser(searchResults);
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

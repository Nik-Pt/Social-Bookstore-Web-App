package myy803.socialbookstore.datamodel.recomstrategies;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.mappers.BookMapper;

@Component
public class RecentOffersStrategy extends AbstractRecommendationsStrategy  {

	@Autowired
	protected BookMapper bookMapper;
	
	@Override
	protected List<BookDto> retrieveRecommendedBooks(UserProfile userProfile) {
		ArrayList<BookDto> bookDtos = new ArrayList<BookDto>();
	
		return getMostRecentOffers(bookDtos);		
	}
	
	private List<BookDto> getMostRecentOffers(List<BookDto> bookDtos){
		List<Book> books = bookMapper.findAll();
				
		Collections.reverse(books);
		
		List<Book> latestBooks = new ArrayList<>();
		for (int i = 0; i < Math.min(10, books.size()); i++) {
			latestBooks.add(books.get(i));
		}
		
		books.clear();
		books.addAll(latestBooks);
			
		for (Book book : books) {
			bookDtos.add(book.buildDto());
		}
		
		return bookDtos;
	}	
}

package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.formsdata.BookDto;

public interface BookOfferService {
	
	public List<BookDto> getBookOffers(String username);
	public void saveBookOffer(String username, BookDto bookDto);
	public void deleteBookOffer(int bookId);
	public List<BookCategory> getAllBookCategories();
	
}

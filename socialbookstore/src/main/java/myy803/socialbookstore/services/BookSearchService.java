package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.SearchDto;

public interface BookSearchService {
	public List<BookDto> searchBooks(SearchDto searchDto);
	public List<BookDto> getBooksNotOwnedByTheUser(List<BookDto> books);
	public List<BookDto> getBooksNotRequestedByTheUser(List<BookDto> books);
}

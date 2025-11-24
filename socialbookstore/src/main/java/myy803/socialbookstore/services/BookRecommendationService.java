package myy803.socialbookstore.services;

import java.util.List;

import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.formsdata.RecommendationsDto;

public interface BookRecommendationService {
	public List<BookDto> recommendBooks(RecommendationsDto recomDto);
	public List<BookDto> getBooksNotOwnedByTheUser(List<BookDto> books);
	public List<BookDto> getBooksNotRequestedByTheUser(List<BookDto> books);
}

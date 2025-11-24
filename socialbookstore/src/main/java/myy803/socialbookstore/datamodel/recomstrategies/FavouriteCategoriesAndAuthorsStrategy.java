package myy803.socialbookstore.datamodel.recomstrategies;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;

@Component
public class FavouriteCategoriesAndAuthorsStrategy extends AbstractRecommendationsStrategy {
	
	protected List<BookDto> retrieveRecommendedBooks(UserProfile userProfile) {
		ArrayList<BookDto> bookDtos = new ArrayList<BookDto>();
		bookDtos.addAll(userProfile.getBooksFromFavouriteAuthors());
		bookDtos.addAll(userProfile.getBooksOfFavouriteCategories());
		
		Set<String> nameSet = new HashSet<>();
		List<BookDto> distinctBookDtos = bookDtos.stream()
		            .filter(e -> nameSet.add(String.valueOf(e.getId())))
		            .collect(Collectors.toList());
		
		return distinctBookDtos;
	}
}

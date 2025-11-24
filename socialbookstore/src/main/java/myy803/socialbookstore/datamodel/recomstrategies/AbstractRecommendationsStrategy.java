package myy803.socialbookstore.datamodel.recomstrategies;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.mappers.UserProfileMapper;

public abstract class AbstractRecommendationsStrategy implements RecommendationsStrategy{

	@Autowired
	protected UserProfileMapper userProfileMapper;
	
	public List<BookDto> recommend(String username) {
		UserProfile userProfile = userProfileMapper.findByUsername(username);
		List<BookDto> bookDtos = retrieveRecommendedBooks(userProfile);
	
		return bookDtos;
	}
	
	protected abstract List<BookDto> retrieveRecommendedBooks(UserProfile userProfile);
	
}

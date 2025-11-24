package myy803.socialbookstore.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import myy803.socialbookstore.datamodel.BookCategory;
import myy803.socialbookstore.datamodel.UserProfile;
import myy803.socialbookstore.formsdata.BookDto;
import myy803.socialbookstore.mappers.BookAuthorMapper;
import myy803.socialbookstore.mappers.BookCategoryMapper;
import myy803.socialbookstore.mappers.BookMapper;
import myy803.socialbookstore.mappers.UserProfileMapper;

@Service
public class BookOfferServiceImpl implements BookOfferService{

	@Autowired
	private UserProfileMapper userProfileMapper;
	
	@Autowired
	private BookCategoryMapper bookCategoriesMapper;
	
	@Autowired
	private BookAuthorMapper bookAuthorMapper;
	
	@Autowired
	private BookMapper bookMapper;

	@Override
	public List<BookDto> getBookOffers(String username) {
		Optional<UserProfile> optUserProfile = userProfileMapper.findById(username);
		UserProfile userProfile = optUserProfile.get();
		List<BookDto> bookOffersDtos = userProfile.buildBookOffersDtos();
		
		return bookOffersDtos;
	}

	@Override
	public void saveBookOffer(String username, BookDto bookOfferDto) {
		Optional<UserProfile> optUserProfile = userProfileMapper.findById(username);
		UserProfile userProfile = optUserProfile.get();
		userProfile.addBookOffer(bookOfferDto.buildBookOffer(bookAuthorMapper, bookCategoriesMapper));
		
		userProfileMapper.save(userProfile);		
	}
	
	@Override
	@Transactional
	public void deleteBookOffer(int bookId) {
		bookMapper.deleteById(bookId);	
	}

	@Override
	public List<BookCategory> getAllBookCategories() {
        
		return bookCategoriesMapper.findAll();
    }


}

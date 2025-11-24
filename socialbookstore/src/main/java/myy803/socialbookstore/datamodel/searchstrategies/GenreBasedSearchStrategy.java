package myy803.socialbookstore.datamodel.searchstrategies;

import java.util.List;

import org.springframework.stereotype.Component;

import myy803.socialbookstore.datamodel.Book;
import myy803.socialbookstore.formsdata.SearchDto;

@Component
public class GenreBasedSearchStrategy extends AbstractSearchStrategy  {

	@Override
	protected List<Book> makeInitialListOfBooks(SearchDto searchDto) {
		List<Book> books = bookMapper.findByTitleContaining(searchDto.getTitle());
		
		if(!books.isEmpty()) {
			for (Book book: bookMapper.findAll()) {
				if (book.getCategory().getName().equals(books.get(0).getCategory().getName()) 
						&& !books.contains(book)) {
					books.add(book);
				}
			}
		}
		return books;
	}

	@Override
	protected boolean checkIfAuthorsMatch(SearchDto searchDto, Book book) {
		boolean authorsMatch;
		authorsMatch = book.authorsListIncludes(searchDto.getAuthors());
		return authorsMatch;
	}
}

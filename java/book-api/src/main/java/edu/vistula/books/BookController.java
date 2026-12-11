package edu.vistula.books;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository repository;
    private final AuthorRepository authorRepository;
    public BookController(BookRepository repository,AuthorRepository authorRepository){this.repository=repository;this.authorRepository=authorRepository;}
    @GetMapping public List<Book> all(){return repository.findAll();}
    @GetMapping("/{id}") public Book get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody BookRequest input){
        Book book=new Book(input.title(),input.description(),input.isbn());
        book.setAuthor(findAuthor(input.authorId()));
        return repository.save(book);
    }
    @PutMapping("/{id}") public Book update(@PathVariable Long id,@RequestBody BookRequest input){
        Book existing=get(id); existing.setTitle(input.title()); existing.setDescription(input.description()); existing.setIsbn(input.isbn());
        existing.setAuthor(findAuthor(input.authorId()));
        return repository.save(existing);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){repository.delete(get(id));}
    private Author findAuthor(Long authorId){
        if(authorId==null) return null;
        return authorRepository.findById(authorId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Author not found"));
    }
}

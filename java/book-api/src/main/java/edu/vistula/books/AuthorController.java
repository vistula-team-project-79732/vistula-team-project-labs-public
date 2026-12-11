package edu.vistula.books;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    private final AuthorRepository repository;
    private final BookRepository bookRepository;

    public AuthorController(AuthorRepository repository, BookRepository bookRepository) {
        this.repository = repository;
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Author> all() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Author get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author create(@RequestBody Author author) {
        return repository.save(new Author(author.getFirstName(), author.getLastName()));
    }

    @GetMapping("/{id}/books")
    public List<Book> books(@PathVariable Long id) {
        get(id);
        return bookRepository.findByAuthor_Id(id);
    }
}

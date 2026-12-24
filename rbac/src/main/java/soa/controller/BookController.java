package soa.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.model.Book;
import soa.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

	BookService BS;
	
	public BookController(BookService BS)
	{
		this.BS = BS;
	}
	
	@PostMapping("books")
	public Object books(@RequestBody Book B)
	{
		return BS.addBook(B);
	}
	
	@GetMapping("books")
	public Object books()
	{
		return BS.getAllBooks();
	}
	
	@GetMapping("books/{id}")
	public Object books(@PathVariable Long id)
	{
		return BS.getBookByID(id);
	}
	
	@PutMapping("books/{id}")
	public Object books(@PathVariable Long id, @RequestBody Book B)
	{
		return BS.updateBook(id, B);
	}
	
	@DeleteMapping("books/{id}")
	public Object deleteBook(@PathVariable Long id)
	{
		return BS.deleteBook(id);
	}
}

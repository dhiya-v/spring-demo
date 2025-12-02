package com.example.demo.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo.Repository.bookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.demo.Models.BookModel; 
@Controller
public class bookController {
	@GetMapping("/addbook")
	public String Book(Model model) {
	    model.addAttribute("message", "Enter Your boook Details");
	    return "addbook";
	}
	
	@Autowired
	private bookRepository bookRepository;
	
	@PostMapping("/savebook") 
	public String SaveBooks(BookModel book,Model model) {
		bookRepository.save(book);
	    return "redirect:/books"; 
	} 
	
	 @GetMapping("/books")
	    public String viewBooks(Model model) {
	        model.addAttribute("bookList", bookRepository.findAll());
	        return "booklist";
	    }
}





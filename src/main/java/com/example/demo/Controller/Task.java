package com.example.demo.Controller;
import com.example.demo.Models.Product;
import com.example.demo.Models.Student;
import java.util.*;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class Task {
	@GetMapping("/student")
	public String student() {
		return  "Student";
	}
	
	@GetMapping("/concert")
	public String Concert() {
		return "musicConcert";
	}
	
	@GetMapping("/start")
		public String redirectToProtfolio() {
			return "redirect:/portfolio";
		}
	
	@GetMapping("/portfolio")
	public String Protfolio() {
		return "portfolio";
	}
	
	@GetMapping("/start2")
	public String redirectToWelcome() {
		return "redirect:/welcome";
	}
 
	@GetMapping("/welcome")
	public String welcome() {
		return "welcome";
	}
	
	@GetMapping("/home")
	public String Home(Model model) {
		String message ="The beautiful thing about learning is that no one can take it away from you.";
		model.addAttribute("message",message); 
		String hello ="<h1>Hello from Spring Boot!</h1>";
		model.addAttribute("hello",hello);
		boolean status = false;
		model.addAttribute("status",status);		
		return "home";
	}
	
	@GetMapping("/movie")
	public String Movie(Model mod)
	{
		boolean isLogged = true;
		mod.addAttribute("status",isLogged);
		return "movie";
	}
	
	 @GetMapping("/single-product")
	    public String getSingleProduct(Model model) {
	        Product product = new Product(101, "Sugar", 55.5);
	        model.addAttribute("product", product);
	        return "single-product";
	    }
	 
	 @GetMapping("/product-list")
	    public String productList(Model model) {

	        List<Product> list = new ArrayList<>();
	        list.add(new Product(101, "Sugar", 55.5));
	        list.add(new Product(102, "Salt", 20.0));
	        list.add(new Product(103, "Wheat Flour", 38.75));

	        model.addAttribute("products", list);

	        return "product"; 
	    } 
	 
	 @GetMapping("/student-info")
	    public String getSingleStudent(Model model) {
	        Student s = new Student(101, "Anjali Sharma", 92.5);
	        model.addAttribute("student", s);
	        return "student-info";
	    }
	 
	 @GetMapping("/student-list")
	    public String studentList(Model model) {

	        List<Student> list2 = new ArrayList<>();
	        list2.add( new Student(101, "Anjali Sharma", 92.5));
	        list2.add(new Student(102, "Rohit Mehta ", 85.0));
	        list2.add(new Student(103, " Sneha Iyer",  78.6));
	        model.addAttribute("students", list2);
	        return "student-list"; 
	    }
	 
	 @GetMapping("/")
	 public String Homepg() {
		 return "homepg";
	 }
	 
	 
	 @GetMapping("/product")
	 public String ProductPg()
	 {
		 return "productpg";
	 }
}

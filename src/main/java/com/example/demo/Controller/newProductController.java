package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.demo.Models.newProductModel; 
@Controller
public class newProductController {

	@GetMapping("/newproduct")
	public String Product(Model model) {
	    model.addAttribute("message", "Enter Your product Details");
	    return "p";
	}
	@Autowired
	private ProductRepository productRepository;
	@PostMapping("/save-product") 
	public String Product(newProductModel productData,Model model) {
	    
		newProductModel n = new newProductModel();
	    n.setName(productData.getName());
	    n.setDescription(productData.getDescription());    
	    n.setPrice(productData.getPrice()); 
	    productRepository.save(n);
	    
	    model.addAttribute("message", "The product " + productData.getName() +" is saved successfully");
	    model.addAttribute("id", n.getId());
        model.addAttribute("des", n.getDescription());
	    
	    
	    return "psucess"; 
	} 

}

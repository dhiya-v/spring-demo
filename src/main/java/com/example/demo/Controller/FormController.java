package com.example.demo.Controller;

import  com.example.demo.Models.FormDetails;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class FormController {
	
	@GetMapping("/form")
	public String showForm()
	{
		return "formpg";
	}
	
	@GetMapping("/submit")
	public String handleForm(@RequestParam String name,Model model)
	{
		model.addAttribute("username",name);
		return "resultpg";
	}
	
	@GetMapping("/event")
	public String trainingForm(Model mod)
	{
		FormDetails fd = new FormDetails();
		mod.addAttribute("fd",fd);
		return "eventform";

	}
	
	@PostMapping("/register")
	public String submitForm(@Valid @ModelAttribute("fd") FormDetails fd,BindingResult result,Model model) {
		System.out.println("hi");
		model.addAttribute("user", fd);
        if (result.hasErrors()) {
            return "eventform";
        } else {
            return "success";
        }
		
	}
	
	
	
}

package com.example.demo.Models;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
@Entity 

public class BookModel {
	@Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    public Integer id;
	public void setId(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return id;
    }
    
    private String name;
    private String author;
    private Float price;
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setauthor(String author) {
        this.author = author;
    }
    public Float getPrice() {
        return price;
    }	
    public void setPrice(Float price) {
        this.price = price;
    }
	
	

}



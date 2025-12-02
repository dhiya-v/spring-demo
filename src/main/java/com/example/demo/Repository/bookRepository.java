
package com.example.demo.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import com.example.demo.Models.BookModel;

public interface bookRepository extends JpaRepository<BookModel,Integer> { 
	
}
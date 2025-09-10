package com.example.Book_Managemant.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Book_Managemant.entity.Book;
import com.example.Book_Managemant.entity.User;
import com.example.Book_Managemant.repo.BookRepository;

@Service
public class BookService {
	
@Autowired
private BookRepository bookRepository;


public List<Map<String, Object>> getAllDetailsbook() {
	return bookRepository.getAlldetails();
}

	public void save( Book book) {
		bookRepository.save(book);

	}
	public Book findById(Long Id) {
		return bookRepository.findById(Id).get();

	}

	public List<Map<String, Object>> getAllBookDetails() {
		return bookRepository.getbookinuserDetails();
	}

	public List<Map<String, Object>> getAllBookDetailsID(Long id) {
		return bookRepository.getbookinuseridDetails(id);
	}

	public List<Map<String, Object>> getAutherName(String name) {
		return bookRepository.getAutherName(name);
		
	}

}

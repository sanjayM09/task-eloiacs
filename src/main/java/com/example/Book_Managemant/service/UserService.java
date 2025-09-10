package com.example.Book_Managemant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Book_Managemant.entity.User;
import com.example.Book_Managemant.repo.UserRepository;



@Service
public class UserService {
	
	@Autowired
	private UserRepository repository;

	public List< User> listAll() {
		return this.repository.findAll();

	}

	public void save( User user) {
		repository.save(user);

	}

	public User findById(Long userId) {
		return repository.findById(userId).get();

	}


}

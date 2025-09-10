package com.example.Book_Managemant.repo;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.Book_Managemant.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{


	Optional<User> findByEmail (String username);
	
	@Query(value = "select u.user_id as id,u.roles,u.email as email,u.email,u.phone_number as phone_number,u.status  from user as u		"
			+ "where u.user_id =:id ; ", nativeQuery = true)
	List<Map<String, Object>> getManagerDetailsById(@Param("id") long id);
}

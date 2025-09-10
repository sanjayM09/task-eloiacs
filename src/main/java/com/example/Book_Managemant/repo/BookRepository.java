package com.example.Book_Managemant.repo;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.Book_Managemant.entity.Book;


public interface BookRepository extends JpaRepository<Book, Long>{
	
	
	@Query(value = "select b.book_id as bookId,b.auther_name as autherName,b.book_name as bookName,b.status,b.user_id as userId,b.rename,\r\n"
			+ " u.email,u.phone_number as phoneNumber,u.status,u.date\r\n"
			+ " from book as b \r\n"
			+ " join user as u on u.user_id = b.user_id", nativeQuery = true)
	List<Map<String, Object>> getAlldetails();
	
	@Query(value = "select b.book_id as bookId,b.auther_name as autherName,b.book_name as bookName,b.status,b.user_id as userId,b.rename,\r\n"
			+ " u.email,u.phone_number as phoneNumber,u.status as userStatus,u.date\r\n"
			+ " from book as b \r\n"
			+ " join user as u on u.user_id = b.user_id", nativeQuery = true)
	List<Map<String, Object>> getbookinuserDetails();
	
	
	@Query(value = "select b.book_id as bookId,b.auther_name as autherName,b.book_name as bookName,b.status,b.user_id as userId,b.rename,\r\n"
			+ " u.email,u.phone_number as phoneNumber,u.status as userStatus,u.date\r\n"
			+ " from book as b \r\n"
			+ " join user as u on u.user_id = b.user_id"
			+ " where b.user_id=:id", nativeQuery = true)
	List<Map<String, Object>> getbookinuseridDetails(@Param("id") Long id);
	
	@Query(value = "select b.book_id as bookId,b.auther_name as autherName,b.book_name as bookName,b.status,b.rename"
			+ " from book as b "
			+ " where b.auther_name=:name", nativeQuery = true)
	List<Map<String, Object>> getAutherName(@Param("name") String name);

}

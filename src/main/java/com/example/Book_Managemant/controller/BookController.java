package com.example.Book_Managemant.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Book_Managemant.entity.Book;
import com.example.Book_Managemant.entity.User;
import com.example.Book_Managemant.service.BookService;


@RestController
@RequestMapping("/api")
@CrossOrigin
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	
	
	
	@GetMapping("/book/list")
	public List<Map<String, Object>> getAllBook() {
		return bookService.getAllDetailsbook();
	}
	
	
	@PostMapping("/book/save")
	public ResponseEntity<?> saveAppointment(@RequestBody Book book) {
		try {
			
			
       	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
         String formattedDate = LocalDate.now().format(formatter);  
         book.setDate(LocalDate.parse(formattedDate, formatter));  
         book.setStatus(true);
         
         bookService.save(book);
    Long id =  book.getBookId();
         book.setRename("BO-"+id);
         bookService.save(book);
			return ResponseEntity.status(HttpStatus.OK).body("book details saved successfully.");
		} catch (Exception e) {
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error: " + e.getMessage());

		}

	}
	
	@GetMapping("/book/auther/{name}")
	public List<Map<String, Object>> getAllAuthername(@PathVariable String name) {
		return bookService.getAutherName(name);
	}
	
	@PutMapping("/book/status/{id}")
	public ResponseEntity<Boolean> UserStatus(@PathVariable long id) {
		try {
			Book user = bookService.findById(id);
			if (user != null) {
				boolean currentStatus = user.isStatus();
				user.setStatus(!currentStatus);
				bookService.save(user);
			} else {
				return ResponseEntity.ok(false);
			}
			return ResponseEntity.ok(user.isStatus());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
		}
	}
	
//	one user multiple bookId
	
	@GetMapping("/book/user/view")
	public ResponseEntity<Object> getAllBooking() {
	    try {
	        List<Map<String, Object>> bookingList = new ArrayList<>();
	        List<Map<String, Object>> bookingRole = bookService.getAllBookDetails();

	        Map<String, Map<String, List<Map<String, Object>>>> bookingGroupMap =
	                bookingRole.stream().collect(Collectors.groupingBy(
	                        action -> action.get("userId").toString(),
	                        Collectors.groupingBy(action -> action.get("bookId").toString())
	                ));

	        for (Entry<String, Map<String, List<Map<String, Object>>>> bookingLoop : bookingGroupMap.entrySet()) {
	            Map<String, Object> bookingMap = new HashMap<>();
	            bookingMap.put("userId", Long.parseLong(bookingLoop.getKey()));

	            List<Map<String, Object>> roomNumberList = new ArrayList<>();
	            for (Entry<String, List<Map<String, Object>>> roomListLoop : bookingLoop.getValue().entrySet()) {

	                Map<String, Object> roomNumberMap = new HashMap<>();
	                roomNumberMap.put("bookId", roomListLoop.getKey());
	                roomNumberMap.put("autherName", roomListLoop.getValue().get(0).get("autherName"));
	                roomNumberMap.put("bookName", roomListLoop.getValue().get(0).get("bookName"));
	                roomNumberMap.put("status", roomListLoop.getValue().get(0).get("status"));
	                roomNumberMap.put("rename", roomListLoop.getValue().get(0).get("rename"));

	                bookingMap.put("email", roomListLoop.getValue().get(0).get("email"));
	                bookingMap.put("phoneNumber", roomListLoop.getValue().get(0).get("phoneNumber"));

	                roomNumberList.add(roomNumberMap);
	            }
	            bookingMap.put("bookList", roomNumberList);
	            bookingList.add(bookingMap);
	        }

	        return ResponseEntity.ok(bookingList);
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
	    }
	}
	
	@GetMapping("/book/user/view/{userId}")
	public ResponseEntity<Object> getAllBookingId(@PathVariable(name = "userId") Long id) {
	    try {
	        List<Map<String, Object>> bookingList = new ArrayList<>();
	        List<Map<String, Object>> bookingRole = bookService.getAllBookDetailsID(id);

	        Map<String, Map<String, List<Map<String, Object>>>> bookingGroupMap =
	                bookingRole.stream().collect(Collectors.groupingBy(
	                        action -> action.get("userId").toString(),
	                        Collectors.groupingBy(action -> action.get("bookId").toString())
	                ));

	        for (Entry<String, Map<String, List<Map<String, Object>>>> bookingLoop : bookingGroupMap.entrySet()) {
	            Map<String, Object> bookingMap = new HashMap<>();
	            bookingMap.put("userId", Long.parseLong(bookingLoop.getKey()));

	            List<Map<String, Object>> roomNumberList = new ArrayList<>();
	            for (Entry<String, List<Map<String, Object>>> roomListLoop : bookingLoop.getValue().entrySet()) {

	                Map<String, Object> roomNumberMap = new HashMap<>();
	                roomNumberMap.put("bookId", roomListLoop.getKey());
	                roomNumberMap.put("autherName", roomListLoop.getValue().get(0).get("autherName"));
	                roomNumberMap.put("bookName", roomListLoop.getValue().get(0).get("bookName"));
	                roomNumberMap.put("status", roomListLoop.getValue().get(0).get("status"));
	                roomNumberMap.put("rename", roomListLoop.getValue().get(0).get("rename"));

	                bookingMap.put("email", roomListLoop.getValue().get(0).get("email"));
	                bookingMap.put("phoneNumber", roomListLoop.getValue().get(0).get("phoneNumber"));

	                roomNumberList.add(roomNumberMap);
	            }
	            bookingMap.put("bookList", roomNumberList);
	            bookingList.add(bookingMap);
	        }

	        return ResponseEntity.ok(bookingList);
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
	    }
	}
}

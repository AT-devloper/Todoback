package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Model.Todo;
import com.example.Service.ToService;

@RestController
@RequestMapping("/api")
public class ToController {
	@Autowired
	ToService toService;
	
	@PostMapping("/save")
	public Todo name(@RequestBody Todo t) {
		return toService.saveData(t);		
	}						// http://localhost:8080/api/get
	
	@GetMapping("/get")
	private List<Todo> get() {
		return toService.getdata();
	}						// http://localhost:8080/api/get
	
	@DeleteMapping("/del/{id}")		
	public String del(@PathVariable Integer id) {
		return toService.delete(id);	
	}					// http://localhost:8080/api/del/2 <- (id)
	
	@GetMapping("/page")
	public List<Todo> pagi(@RequestParam int pg,@RequestParam int size) {
		return toService.pagi(pg,size);
	}				// http://localhost:8080/api/page?pg=0&size=3
	
	@PostMapping("/sort")
	public List<Todo> sortby(@RequestParam String field , @RequestParam String direction) {
		return toService.sortbyfield(field, direction);
		
	}
	
	@PostMapping("/filter")
	public List<Todo> name(@RequestParam String title) {
		return toService.filter(title);
	}

 
	
	
	
	
	
	
}

package com.example.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.Model.Todo;
import com.example.Repository.ToRepository;

@Service
public class ToService {
	
	@Autowired
	ToRepository toRepository;
	
	public Todo saveData(Todo t) {
	    return toRepository.save(t);  
	}									
	 
	public List<Todo> getdata() {
		return toRepository.findAll();
	}									
	
	public String delete(Integer id) {
		toRepository.deleteById(id);
		return "Deleted";			
	}

	public List<Todo> pagi(int pg, int size) {
		Page<Todo> page=toRepository.findAll(PageRequest.of(pg, size));
		return page.getContent();
	}
	
	public List<Todo> sortbyfield(String field , String direction) {
		Sort sort=direction.equals("asc")? Sort.by(field).ascending()
				: Sort.by(field).descending();
		return toRepository.findAll(sort);
	}
	
	public List<Todo> filter(String title) {
		return toRepository.findByTitle(title);
		
	}
	
	
	
	
	
}

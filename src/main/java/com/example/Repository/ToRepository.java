package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Model.Todo;
import java.util.List;


public interface ToRepository extends JpaRepository<Todo,Integer >{

	
	List<Todo> findByTitle(String title);

}

package com.example.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Todo {
	
@Id
@Column
@GeneratedValue(strategy = GenerationType.IDENTITY)
Integer id;

@Column
String title;

@Column
String todo;

public Integer getId() {
	return id;
}

public void setId(Integer id) {
	this.id = id;
}

public String getTitle() {
	return title;
}

public void setTitle(String title) {
	this.title = title;
}

public String getTodo() {
	return todo;
}

public void setTodo(String todo) {
	this.todo = todo;
}

}

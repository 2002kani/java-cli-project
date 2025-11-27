package main.model;

import java.util.ArrayList;
import java.util.List;

public class Ticket {
	private static int idCounter = 0;
	private final int id;
	
	private String title;
	private String description;
	private Tag tags;
	
	public Ticket(String title, String description, Tag tags) {
		idCounter++;
		this.id = idCounter;
		
		this.title = title;
		this.description = description;
		this.tags = tags;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getDescription() {
		return description;
	}
	
	public Tag getTags() {
		return tags;
	}
	
	public void printTicket() {
		System.out.println(title + " | " + description + " | " + tags);
	}
}

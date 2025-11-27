package main;

import java.util.Scanner;

import main.exceptionHandling.NoTicketsException;
import main.model.Tag;
import main.model.Ticket;
import main.model.TicketSet;

public class Menu {
	private final Scanner sc;
	private final TicketSet ticketSet;

	public Menu() {
		sc = new Scanner(System.in);
		ticketSet = new TicketSet();
	}
	
	public void startCli() {
		int selection = 0;
		
		do {
			startMenu();
			System.out.print("Selection: ");
			selection = sc.nextInt();
			System.out.println("");
			
			switch(selection) {
				case 1: createTicket();
					break;
				case 2: showTickets();
					break;
				case 3: //XYZ
					break;
				case 4: exit();
					break;
				default: System.out.println("(Incorrect input. Try again.)");
			}
			
		}while(selection !=4);
	}
	
	public void startMenu(){
		System.out.println("=== Ticket Tracker CLI ===");
		System.out.println("");
        System.out.println("(1) Create Ticket");
        System.out.println("(2) Show Tickets");
        System.out.println("(3) Delete Tickets");
        System.out.println("(4) Leave");
        System.out.println("");
        System.out.println("==========================");
	}
	
	public void createTicket() {
		sc.nextLine();
		System.out.println();
		
		System.out.println("Ticket title: ");
		String title = sc.nextLine();
		
		System.out.println("Ticket description: ");
		String description = sc.nextLine();
		
		// System.out.println("Ticket tag: ");
		Tag[] values = Tag.values();
		
		for(int i = 0; i < values.length; i++) {
			System.out.println("(" + (i+1) + ") " + values[i]);
		}
		System.out.println("Select a tag: ");
		int selection = sc.nextInt();
		
		if (selection < 1 || selection > values.length) {
	        System.out.println("Invalid tag selection.");
	        return;
	    }
		Tag selectedTag = values[selection -1];
		
		ticketSet.addTicket(new Ticket(title, description, selectedTag));
	}
	
	public void showTickets() {
		try{
            ticketSet.printAllTickets();
        }catch(NoTicketsException e){
            System.out.println(e.getMessage());
        }
	}
	
	public void exit() {
		System.out.print("\033[H\033[2J");
	    System.out.flush();
		System.out.println("Bis bald...");
		System.exit(0);
		sc.close();
	}
}

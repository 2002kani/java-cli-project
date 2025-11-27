package main.model;

import main.exceptionHandling.NoTicketsException;

import java.util.ArrayList;
import java.util.List;

public class TicketSet {
	private List<Ticket> tickets;
	
	public TicketSet() {
		tickets = new ArrayList<Ticket>();
	}
	
	public void printAllTickets() throws NoTicketsException {
        if(tickets.isEmpty()){
            throw new NoTicketsException("(There are no tickets available yet.)");
        }

		List<Ticket> printedList = new ArrayList<>(tickets);
		for(Ticket ticket : printedList) {
			ticket.printTicket();
			System.out.println();
		}
	}
	
	public void addTicket(Ticket ticket) {
		tickets.add(ticket);
	}
	
	public void removeTicket(Ticket ticket) {
		
	}
}

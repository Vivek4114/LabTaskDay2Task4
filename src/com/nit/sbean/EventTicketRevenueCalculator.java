package com.nit.sbean;

public class EventTicketRevenueCalculator {
	int vipTickets;
	int regularTickets;
	double vipTicketPrice;
	double regularTicketPrice;
	public EventTicketRevenueCalculator(int vipTickets, int regularTickets, double vipTicketPrice,
			double regularTicketPrice) {
		System.out.println("EventTicketRevenueCalculator.EventTicketRevenueCalculator()");
		this.vipTickets = vipTickets;
		this.regularTickets = regularTickets;
		this.vipTicketPrice = vipTicketPrice;
		this.regularTicketPrice = regularTicketPrice;
	}
	
	public double calculateTotalRevenue() {
		return (vipTicketPrice * vipTickets) + (regularTicketPrice * regularTickets); 
	}
	


}

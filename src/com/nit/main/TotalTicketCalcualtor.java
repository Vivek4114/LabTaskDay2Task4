package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbean.EventTicketRevenueCalculator;

public class TotalTicketCalcualtor {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nit/config/appconfig.xml");
		EventTicketRevenueCalculator bean = (EventTicketRevenueCalculator) ctx.getBean("etrc");
		System.out.println("Total Revenue is : " + bean.calculateTotalRevenue());

	}

}

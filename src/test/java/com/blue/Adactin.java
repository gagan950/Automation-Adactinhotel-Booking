package com.blue;

import java.io.IOException;

import com.ama.Baseclass;
import com.pojo.Adactinpojo;

public class Adactin extends Baseclass {
	public static void main(String[] args) throws IOException, InterruptedException {
		alaunchedgebowser();
		apassurl("https://adactinhotelapp.com/");
		amax();
		Adactinpojo go = new Adactinpojo();
		asendkeyswithexceldata(go.getUser(), 1, 0);
		asendkeyswithexceldata(go.getPass(), 1, 3);
		aclick(go.getLogin());
		aselect(go.getLocate());
		aselectbyvisibletext("London");
		aselect(go.getHotels());
		aselectbyvisibletext("Hotel Sunshine");
		aselect(go.getRoom());
		aselectbyvisibletext("Double");
		aselect(go.getNumberofrooms());
		aselectbyvisibletext("4 - Four");
		asendkeyswithexceldata(go.getCheckin(), 1, 7);
		asendkeyswithexceldata(go.getCheckout(), 1, 8);
		aselect(go.getAdultper());
		aselectbyvisibletext("2 - Two");
		aselect(go.getChildernper());
		aselectbyvisibletext("2 - Two");
		aclick(go.getSearch());
		aclick(go.getRadio());
		aclick(go.getContinue());
		asendkeyswithexceldata(go.getFirstname(), 1, 0);
		asendkeyswithexceldata(go.getLastname(), 1, 10);
		asendkeyswithexceldata(go.getAddress(), 1, 9);
		asendkeyswithexceldata(go.getCreditcardno(), 1, 11);
		aselect(go.getCreditcardtype());
		aselectbyvisibletext("VISA");
		aselect(go.getExpirymonth());
		aselectbyvisibletext("July");
		aselect(go.getExpiryyear());
		aselectbyvisibletext("2030");
		asendkeyswithexceldata(go.getCvv(), 1, 12);
		aclick(go.getBooknow());
		atimedelay(10);
		agettext(go.getOrderno());
		
		
	
	}
}

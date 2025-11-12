package com.nit.main;
import com.nt.service.*;

/**
 * Hello world!
 */
public class BankClientApp {
    public static void main(String[] args) {
    	System.out.println("BankClientApp.main()");
    	//create object for bankservice and use the methods
    	BankService service=new BankService();
    	System.out.println("Intrest amount::"+service.SimpleIntrest(100000.0,2.0,12.0));
       
    }
}

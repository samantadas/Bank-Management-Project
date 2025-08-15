import entityList.*;
import GUI.*;

import file.*;


public class Swing {
	public static void main(String[] args) {
		
		CustomerList customerList = new CustomerList();
		BankerList bankerList = new BankerList();

		FileIO.loadCustomerList(customerList);
		FileIO.loadBankerList(bankerList);
		FileIO.loadAccounts(customerList);

		
		new LoginPage(customerList, bankerList);
		
	}
}
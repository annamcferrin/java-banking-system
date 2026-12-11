import java.util.ArrayList;

/**
 * This class contains the code for the BankingSystem assignment. Store names,
 * checking balances, and savings balances in lists. Display the original
 * account information, then perform a $100 transfer, display updated
 * information.
 * 
 * @version 1.0, 10/02/2025
 * @author Anna McFerrin
 */
public class BankingApp {

	private static ArrayList<BankAccount> loadAccounts(ArrayList<String> names, ArrayList<Double> checking,
			ArrayList<Double> savings) {
		ArrayList<BankAccount> accounts = new ArrayList<>();
		for (int i = 0; i < names.size(); i++) {
			accounts.add(new BankAccount(names.get(i), checking.get(i), savings.get(i)));
		}
		return accounts;
	}



	public static void main(String[] args) {
		// names extracting
		String[] namesArray = FileUtils.read("names.txt");

		// checking extracting
		double[] checkingArray = FileUtils.readRealValues("checking.txt");

		// savings extracting
		double[] savingsArray = FileUtils.readRealValues("savings.txt");
		
		//converting arrays to lists
		ArrayList<String> names = CollectionUtils.arrayToList(namesArray);
		ArrayList<Double> checking = CollectionUtils.arrayToList(checkingArray);
		ArrayList<Double> savings = CollectionUtils.arrayToList(savingsArray);
		
		//call loadAccounts
		ArrayList<BankAccount> accounts = loadAccounts(names, checking, savings);

		// display original accounts
		for (BankAccount acct : accounts) {
			System.out.println(acct.getName());
		    System.out.println("Checking: " + acct.getChecking());
		    System.out.println("Savings: " + acct.getSavings());
		    System.out.println();
        }

		// transfer $100 from checking to savings for each account
		for (BankAccount acct : accounts) {
			acct.transferToSavings(100.0);
		}

		// display updated accounts

		System.out.println("After Withdrawal:");
		for (BankAccount acct : accounts) {
		    System.out.println(acct.getName());
		    System.out.println("Checking: " + acct.getChecking());
		    System.out.println("Savings: " + acct.getSavings());
		    System.out.println();
        }

	}

}

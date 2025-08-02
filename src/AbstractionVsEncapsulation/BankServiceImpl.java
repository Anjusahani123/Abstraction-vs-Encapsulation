package AbstractionVsEncapsulation;

import java.util.HashMap;
import java.util.Map;

public class BankServiceImpl implements BankService
{
	    private Map<String, BankAccount> accountMap = new HashMap<>();

	    @Override
	    public void createAccount(String accountNumber, String holder, double balance) {
	        BankAccount account = new BankAccount(accountNumber, holder, balance);
	        accountMap.put(accountNumber, account);
	        System.out.println("Account created successfully.");
	    }

	    @Override
	    public void deposit(String accountNumber, double amount) {
	        BankAccount account = accountMap.get(accountNumber);
	        if (account != null) {
	            account.deposit(amount);
	            System.out.println("Amount deposited.");
	        } else {
	            System.out.println("Account not found.");
	        }
	    }

	    @Override
	    public void withdraw(String accountNumber, double amount) {
	        BankAccount account = accountMap.get(accountNumber);
	        if (account != null) {
	            account.withdraw(amount);
	            System.out.println("Amount withdrawn.");
	        } else {
	            System.out.println("Account not found.");
	        }
	    }

	    @Override
	    public void showAccountDetails(String accountNumber) {
	        BankAccount account = accountMap.get(accountNumber);
	        if (account != null) {
	            System.out.println("Account Holder: " + account.getAccountHolder());
	            System.out.println("Account Number: " + account.getAccountNumber());
	            System.out.println("Balance: $" + account.getBalance());
	        } else {
	            System.out.println("Account not found.");
	        }
	    }
}

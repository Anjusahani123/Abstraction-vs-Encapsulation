package AbstractionVsEncapsulation;

public interface BankService
{
	    void createAccount(String accountNumber, String holder, double balance);
	    void deposit(String accountNumber, double amount);
	    void withdraw(String accountNumber, double amount);
	    void showAccountDetails(String accountNumber);
}


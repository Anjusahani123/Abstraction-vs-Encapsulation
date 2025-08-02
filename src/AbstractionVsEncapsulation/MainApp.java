package AbstractionVsEncapsulation;

public class MainApp
{
	    public static void main(String[] args) 
	    {
	        BankService service = new BankServiceImpl();

	        service.createAccount("12345", "Alice", 5000);
	        service.deposit("12345", 1500);
	        service.withdraw("12345", 1000);
	        service.showAccountDetails("12345");
	    }
}

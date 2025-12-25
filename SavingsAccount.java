
public class SavingsAccount extends BankAccount{
	private double rate=0.025;
	private int savingsNumber=0;
	
	private String accountNumber;
	
	/**
	 * @param name is owner's name
	 * @param initialBalance is starting balance
	 */
	public SavingsAccount(String name, double initialBalance) {
		super(name, initialBalance);
		this.accountNumber=super.getAccountNumber()+"-"+savingsNumber;
	}
	public SavingsAccount(SavingsAccount original, double initialBalance) {
		super(original, initialBalance);
		this.savingsNumber=original.savingsNumber+1;
		this.accountNumber=super.getAccountNumber()+"-"+savingsNumber;
	}
	/**
	 * one month of interest to account
	 * 
	 */
	public void postInterest() {
		double monthlyInterest=getBalance()*(rate/12);
		deposit(monthlyInterest);
	}
	/**
	 * @return account number
	 */
	
	@Override
	public String getAccountNumber() {
		return accountNumber;
	}
}

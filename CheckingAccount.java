
public class CheckingAccount extends BankAccount {
	public static final double FEE=0.15;
	/**
	 * @param name owner's name
	 * @param initialAmount starting balance
	 */
	public CheckingAccount(String name, double initialAmount) {
		super(name, initialAmount);
		
		setAccountNumber(getAccountNumber()+"-10");
	}
	/**
	 * @param amount is amount to withdraw
	 * @return true if the withdrawl succeeds, false if it fails
	 */
	@Override
	public boolean withdraw(double amount) {
		amount +=FEE;
		return super.withdraw(amount);
	}
}

package ex1;

public class CreditCard implements IPaymentMethod {
	private String number, holder;
	private double balance; // solde disponible

	public CreditCard(String number, String holder, double balance) {
		this.number = number;
		this.holder = holder;
		this.balance = balance;
	}

	@Override
	public boolean pay(double amount) {
		// TODO Auto-generated method stub
		if (amount <= this.balance) {
			this.balance -= amount;
			System.out.printf("CreditCard (%s) : payé %.2f, reste %.2f%n", holder, amount, balance);
			return true;
		}
		System.out.printf("CreditCard (%s) : fond insuffisant (%.2f)<%.2f>%n", holder, amount, balance);
		return false;
	}

	@Override
	public boolean refund(double amount) {
		// TODO Auto-generated method stub
		this.balance += amount;
		System.out.printf("CreditCard (%s) : remboursé %.2f, solde %.2f%n", holder, amount, balance);
		return true;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.getClass().getSimpleName() + "[" + this.holder + "]";
	}

}

package ex1;

public class Bitcoin implements IPaymentMethod {
	private String walletAddress;
	private double balance;

	public Bitcoin(String walletAddress, double balance) {

		this.walletAddress = walletAddress;
		this.balance = balance;
	}

	@Override
	public boolean pay(double amount) {
		if (amount <= this.balance) {
			this.balance -= amount;
			System.out.printf("Bitcoin (%s) : payé %.4f BTC, reste %.4f%n", walletAddress, amount, balance);
			return true;
		}
		System.out.printf("Bitcoin (%s) : fond insuffisant (%.4f)<%.4f>%n", walletAddress, amount, balance);
		return false;
	}

	@Override
	public boolean refund(double amount) {
		// TODO Auto-generated method stub
		this.balance += amount;
		System.out.printf("Bitcoin (%s) : remboursé %.4f BTC, solde %.4f%n", walletAddress, amount, balance);
		return true;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.getClass().getSimpleName() + "[" + this.walletAddress + "]";
	}

}

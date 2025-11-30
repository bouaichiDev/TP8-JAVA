package ex2;

public class SMSNotification implements INotification {
	private String senderNumber;

	public SMSNotification(String senderNumber) {

		this.senderNumber = senderNumber;
	}

	@Override
	public void send(String recipient, String message) {
		// TODO Auto-generated method stub
		System.out.printf("[SMS] From: %s To: %s — %s%n", senderNumber, recipient, message);

	}

	@Override
	public int getPriority() {
		// TODO Auto-generated method stub
		return 2;
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return "SMS";
	}

}

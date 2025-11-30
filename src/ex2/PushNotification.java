package ex2;

public class PushNotification implements INotification {
	private String appId;

	public PushNotification(String appId) {

		this.appId = appId;
	}

	@Override
	public void send(String recipient, String message) {
		// TODO Auto-generated method stub
		System.out.printf("[Push] App: %s User: %s — %s%n", appId, recipient, message);

	}

	@Override
	public int getPriority() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return "Push";
	}

}

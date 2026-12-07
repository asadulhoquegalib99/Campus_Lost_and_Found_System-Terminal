public class Notification {
    private String recipientUsername;
    private String message;

    public Notification(String recipientUsername, String message) {
        this.recipientUsername = recipientUsername;
        this.message = message;
    }

    public void sendNotification() {
        System.out.println("\n[AUTO-NOTIFICATION SENT TO @" + recipientUsername + "]: " + message);
    }
}
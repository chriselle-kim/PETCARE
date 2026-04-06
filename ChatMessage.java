public class ChatMessage {

    private String sender;    // Client's username, or "Clinic" for admin replies
    private String message;   // The message text
    private String timestamp;

    public ChatMessage(String sender, String message, String timestamp) {
        this.sender    = sender;
        this.message   = message;
        this.timestamp = timestamp;
    }

    public String getDisplayText() {
        return "[" + timestamp + "] " + sender + ":\n  " + message;
    }

    public String getSender()    { return sender; }
    public String getMessage()   { return message; }
    public String getTimestamp() { return timestamp; }
}

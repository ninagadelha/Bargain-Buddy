//package application.Messages.Message;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//
///**
// *
// * @author Caleb and Nate
// */
//
//@Entity
//public class Message {
//
//    /*
//     * The annotation @ID marks the field below as the primary key for the table created by springboot
//     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
//     */
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//    private String message;
//    private int senderId;
//    private int receiverId;
//    private String date;
//    private String time;
//
//    public Message(int senderId, int receiverId, String message, String date, String time) {
//        this.senderId = senderId;
//        this.receiverId = receiverId;
//        this.message = message;
//        this.date = date;
//        this.time = time;
//    }
//
//    public Message() {
//
//    }
//
//    public Message flipSenderReceiver(Message message) {
//        return new Message(message.getReceiverId(), message.getSenderId(), message.getMessage(), message.getDate(), message.getTime());
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getMessage() {
//        return message;
//    }
//
//    public void setMessage(String message) {
//        this.message = message;
//    }
//
//    public int getSenderId() {
//        return senderId;
//    }
//
//    public void setSenderId(int senderId) {
//        this.senderId = senderId;
//    }
//
//    public int getReceiverId() {
//        return receiverId;
//    }
//
//    public void setReceiverId(int receiverId) {
//        this.receiverId = receiverId;
//    }
//
//    public String getDate() {
//        return date;
//    }
//
//    public void setDate(String date) {
//        this.date = date;
//    }
//
//    public String getTime() {
//        return time;
//    }
//
//    public void setTime(String time) {
//        this.time = time;
//    }
//
//}

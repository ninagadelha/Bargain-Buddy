//package application.Notifications;
//
//import jakarta.persistence.*;
//import java.util.ArrayList;
//import java.util.List;
//
//import application.Users.User;
//
///**
// *
// * @author Caleb and Nate
// *
// */
//
//@Entity
//public class Notifications {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//    private int notificationType; //0 for friend request, 1 for new message, 2 for likes, 3 for post
//    private boolean isRead;
//    private String message;
//    private int userId;
//
//    public Notifications(int notificationType, int userId) {
//        this.notificationType = notificationType;
//        this.userId = userId;
//        this.isRead = false;
//        this.message = decideMessage();
//    }
//
//    public Notifications(int userId) {
//        this.userId = userId;
//        this.isRead = false;
//        this.message = decideMessage();
//    }
//
//    public Notifications() {}
//
//    public boolean isRead() {
//        return isRead;
//    }
//
//    public void setRead(boolean read) {
//        isRead = read;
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
//    public int getNotificationType() {
//        return notificationType;
//    }
//
//    public void setNotificationType(int notificationType) {
//        this.notificationType = notificationType;
//        this.message = decideMessage();
//    }
//
//    public int getUserId() {
//        return userId;
//    }
//
//    public void setUserId(int userId) {
//        this.userId = userId;
//    }
//
//    public String getMessage() {
//        return message;
//    }
//
//    public Notifications addNotification(int notificationType) {
//        return new Notifications(notificationType, this.userId);
//    }
//
//    private String decideMessage() {
//        switch (this.notificationType) {
//            case 0:
//                return "Friend Request";
//            case 1:
//                return "New Message";
//            case 2:
//                return "Like";
//            case 3:
//                return "Someone You Follow Posted";
//            default:
//                return "Unknown Notification Type";
//        }
//    }
//
//}

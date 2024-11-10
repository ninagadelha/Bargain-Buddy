//package application.Notifications;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
////import application.Messages.Message.Message;
////import application.Messages.Message.MessageRepository;
//
///**
// *
// * @author Caleb and Nate
// *
// */
//
//@RestController
//public class NotificationsController {
//
//    @Autowired
//    NotificationsRepository notificationsRepository;
//
//    private String success = "{\"message\":\"success\"}";
//    private String failure = "{\"message\":\"failure\"}";
//
//    @GetMapping(path = "/notifications")
//    List<Notifications> getAllNotifications(){
//        return notificationsRepository.findAll();
//    }
//
//    @GetMapping(path = "/notifications/{id}")
//    Notifications getNotificationById(@PathVariable int id){
//        return notificationsRepository.findById(id);
//    }
//
//    @GetMapping(path = "/notification")
//    List<Notifications> getNotificationsByUserId(@RequestParam int userId){
//        return notificationsRepository.findByUserId(userId);
//    }
//
//    @PutMapping(path = "/notifications")
//    String changeNotificationById(@RequestParam int id){
//        Notifications noti = notificationsRepository.findById(id);
//        if(noti == null){
//            return failure;
//        }
//        noti.setRead(true);
//        notificationsRepository.save(noti);
//        return success;
//    }
//
//    @PostMapping(path = "/notifications")
//    String createNotification(@RequestBody Notifications notifications){
//        if(notifications == null) {
//            return failure;
//        }
//        notificationsRepository.save(notifications);
//        return success;
//    }
//
//    @DeleteMapping(path = "/notifications/{id}")
//    String deleteNotification(@PathVariable int id){
//        notificationsRepository.deleteById(id);
//        return success;
//    }
//}

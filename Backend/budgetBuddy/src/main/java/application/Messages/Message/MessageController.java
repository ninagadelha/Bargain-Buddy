//package application.Messages.Message;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
///**
// *
// * @author Caleb and Nate
// *
// */
//
//@RestController
//public class MessageController {
//
//    @Autowired
//    MessageRepository messageRepository;
//
//    private String success = "{\"message\":\"success\"}";
//    private String failure = "{\"message\":\"failure\"}";
//
//    @GetMapping(path = "/messages")
//    List<Message> getAllMessages(){
//        return messageRepository.findAll();
//    }
//
//    @GetMapping(path = "/messages/{id}")
//    Message getLaptopById(@PathVariable int id){
//        return messageRepository.findById(id);
//    }
//
//    @PostMapping(path = "/messages")
//    String createMessage(@RequestBody Message message){
//        if (message == null)
//            return failure;
//        messageRepository.save(message);
//        return success;
//    }
//
//    @PutMapping(path = "/messages/{id}")
//    Message updateMessage(@PathVariable int id, @RequestBody Message request){
//        Message message = messageRepository.findById(id);
//        if(message == null)
//            return null;
//        messageRepository.save(request);
//        return messageRepository.findById(id);
//    }
//
//    @DeleteMapping(path = "/messages/{id}")
//    String deleteMessage(@PathVariable int id){
//        messageRepository.deleteById(id);
//        return success;
//    }
//}
//

package application.Users;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/users")
    List<User> getAllUsers(){
        return userRepository.findAll();
    }

//    @GetMapping(path = "/users/{id}")
//    User getUserById( @PathVariable int id){
//        return userRepository.findById(id);
//    }

    @PostMapping(path = "/createUser")
    //How to make custom request body or do I even need one
    String createUser(@RequestBody User user){
        if (user == null || (user.getName() == null || user.getPassword() == null) || user.getType() == 0 || user.getEmail() == null) {
            //Will have to change to something like "Error in information"
            return failure;
        }
        userRepository.save(user);
        return success;
    }

//    @PutMapping("/users/{id}")
//    User updateUser(@PathVariable int id, @RequestBody User request){
//        User user = userRepository.findById(id);
//        if(user == null)
//            return null;
//        userRepository.save(request);
//        return userRepository.findById(id);
//    }
    
//    @PutMapping("/users/{userId}/laptops/{laptopId}")
//    String assignLaptopToUser(@PathVariable int userId,@PathVariable int laptopId){
//        User user = userRepository.findById(userId);
//        Laptop laptop = laptopRepository.findById(laptopId);
//        if(user == null || laptop == null)
//            return failure;
//        laptop.setUser(user);
//        user.setLaptop(laptop);
//        userRepository.save(user);
//        return success;
//    }

    //Might want to make this stronger so username and password required
    @DeleteMapping(path = "/users/deleteUser")
    String deleteUser(@RequestBody User user){
        //Delete relationships involving user from repository
        //Delete posts involving user from repository
        //Messages may still be visible so don't delete those
        //Delete comments involving user from repository
        //Delete user from repository
        //Realistically probably not much need for error checking since api call isn't publicly available to app users
        if (user == null) {
            return failure;
        }
        //Check if they are a valid user
        String username = user.getName();
        String password = user.getPassword();
        User temp = userRepository.findByName(username);
        if (temp != null && temp.getPassword().compareTo(password) == 0) {
            userRepository.deleteByName(username);
            return success;
        }
        return failure;
    }
}

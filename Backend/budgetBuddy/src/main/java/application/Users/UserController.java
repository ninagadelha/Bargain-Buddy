package application.Users;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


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

    @GetMapping(path = "/users/getId")
    int getUserByName(@RequestParam String name){
        return userRepository.findIdByName(name);
    }

    @GetMapping(path = "/users/{id}")
    User getUserById( @PathVariable int id){
        return userRepository.findById(id);
    }

    @GetMapping(path = "users/login")
    //Getting username and checking the password with username given
//    ResponseEntity<Map<String, String>>
        String logIn(@RequestParam("username") String username, @RequestParam("password") String password){
        User user = userRepository.findByName(username);
        if(user == null){
            return failure; //Returning null if user doesn't exist
        }
        if(user.getPassword().equals(password)){
            user.setIsActive(true); //Setting active to true for being logged in
            userRepository.save(user); //Saving changes to database
            return success;
//            return ResponseEntity.ok(Map.of("message", "success"));
        } else {
            return failure; //Returning null if password doesn't match
//            return ResponseEntity.ok(Map.of("message", "failure"));
        }
    }

    @GetMapping(path = "users/logout")
    String logOut(@RequestParam int id) {
        User user = userRepository.findById(id);
        if (user == null) {
            return failure; //Returning failure if user doesnt exist
        } else {
            user.setIsActive(false); //Setting to false for logging out
            userRepository.save(user); //Saving changes to database
            return success;
        }
    }

    @PutMapping(path = "/edit")
    //id for the user and then the field that they want to change and what they want to change it to
    //and then the password to authorize the change
    String editUser(@RequestParam int id, @RequestParam String field, @RequestParam String replacement, @RequestParam String pass){
        User user = userRepository.findById(id);
        if(user == null){
            return failure;
        }
        if(user.getPassword().equals(pass)) {
            switch (field) {
                case "name":
                    user.setName(replacement);
                    break;
                case "email":
                    user.setEmail(replacement);
                    break;
                case "location":
                    user.setLocation(replacement);
                    break;
                case "password":
                    user.setPassword(replacement);
                    break;
                default:
                    return failure;
            }
            userRepository.save(user);
            return success;
        } else {
            return failure;
        }
    }

    @PostMapping(path = "/createUser")
    //How to make custom request body or do I even need one
    String createUser(@RequestBody User user){
        if (user == null || user.getName() == null || userRepository.existsByName(user.getName()) || user.getPassword() == null || user.getType() == 0 || user.getEmail() == null) {
            //Will have to change to something like "Error in information"
            return failure;
        }
        userRepository.save(user);
        return success;
    }


    //Might want to make this stronger so username and password required
    @DeleteMapping(path = "/users/deleteUser")
    String deleteUser(@RequestParam String username, @RequestParam String password){
        //Delete relationships involving user from repository
        //Delete posts involving user from repository
        //Messages may still be visible so don't delete those
        //Delete comments involving user from repository
        //Delete user from repository
        //Realistically probably not much need for error checking since api call isn't publicly available to app users

        User temp = userRepository.findByName(username);
        if (temp != null && temp.getPassword().compareTo(password) == 0) {
            userRepository.deleteByName(username);
            return success;
        }
        return failure;
    }
}

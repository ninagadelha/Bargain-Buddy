package application.Users;

import java.util.List;

import application.Posts.PostDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";


    @Operation(summary = "Get all users")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved users",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = User.class))),
    })
    @GetMapping(path = "/users")
    List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @Operation(summary = "Get userId by name")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved user id",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Username not found",
                    content = @Content)
    })
    @GetMapping(path = "/users/getId")
    int getUserIdByName(@RequestParam String name){
        return userRepository.findIdByName(name);
    }

    @Operation(summary = "Get user by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved user",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "404",
                    description = "UserId not found",
                    content = @Content)
    })
    @GetMapping(path = "/users/{id}")
    User getUserById( @PathVariable int id){
        return userRepository.findById(id);
    }



    @Operation(summary = "Login a user with username and password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully logged in user",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "404",
                    description = "User credentials not found",
                    content = @Content)
    })
    @GetMapping(path = "users/login")
    //Getting username and checking the password with username given
//    ResponseEntity<Map<String, String>>
    User logIn(@RequestParam("username") String username, @RequestParam("password") String password){
        User user = userRepository.findByName(username);
        if(user == null){
            return null; //Returning null if user doesn't exist
        }
        if(user.getPassword().equals(password)){
            user.setIsActive(true); //Setting active to true for being logged in
            userRepository.save(user); //Saving changes to database
            return user;
    //            return ResponseEntity.ok(Map.of("message", "success"));
        } else {
            return null; //Returning null if password doesn't match
    //      return ResponseEntity.ok(Map.of("message", "failure"));
        }
}

    @Operation(summary = "Login a user with username and password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully logged in user",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "User credentials not found",
                    content = @Content)
    })
    @GetMapping(path = "users/login/string")
    String logInString(@RequestParam("username") String username, @RequestParam("password") String password){
        User user = userRepository.findByName(username);
        if(user == null){
            return failure; //Returning null if user doesn't exist
        }
        if(user.getPassword().equals(password)){
            user.setIsActive(true); //Setting active to true for being logged in
            userRepository.save(user); //Saving changes to database
            return success;
        } else {
            return failure; //Returning null if password doesn't match
        }
    }


    @Operation(summary = "Login a user with username and password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully logged in user",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "404",
                    description = "User credentials not found",
                    content = @Content)
    })
    @GetMapping(path = "users/login/json")
    String logInJson(@RequestParam("username") String username, @RequestParam("password") String password){
        User user = userRepository.findByName(username);
        if(user == null) {
            return failure; //Returning null if user doesn't exist
        }
        if(user.getPassword().equals(password)){
            user.setIsActive(true); //Setting active to true for being logged in
            String json = "{" +
                    "\"username\":\"" + user.getName() + "\","
                    + "\"password\":\"" + user.getPassword() + "\","
                    + "\"isActive\":\"" + user.getIsActive() + "\","
                    + "\"id\":" + user.getId() + ","
                    + "\"email\":\"" + user.getEmail() + "\","
                    + "\"location\":\"" + user.getLocation() + "\","
                    + "\"dob\":\"" + user.getDOB() + "\","
                    + "\"type\":" + user.getType() +
                    "}";
            userRepository.save(user); //Saving changes to database
            return json;
//            return ResponseEntity.ok(Map.of("message", "success"));
        } else {
            return failure; //Returning null if password doesn't match
//            return ResponseEntity.ok(Map.of("message", "failure"));
        }
    }


    @Operation(summary = "Logout a user using username and password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully logged out user",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "User id not found",
                    content = @Content)
    })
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

    @Operation(summary = "Edit a user based on given field")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200",
                description = "User updated successfully",
                content = @Content),
        @ApiResponse(responseCode = "400",
                description = "Invalid field provided or other input issues",
                content = @Content),
        @ApiResponse(responseCode = "404",
                description = "User not found",
                content = @Content),
    })
    @PutMapping(path = "/edit")
    //id for the user and then the field that they want to change and what they want to change it to
    //and then the password to authorize the change
    String editUser(@RequestParam int id, @RequestParam String field, @RequestParam String replacement, @RequestParam String pass){
        User user = userRepository.findById(id);
        if(user == null){
            return null;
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


    @Operation(summary = "Edit all fields of given user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "User edited successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "400",
                    description = "Invalid field provided",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "User not found",
                    content = @Content),
    })
    @PutMapping(path = "/editAllFields")
    User editAllFields(@RequestParam int id, @RequestBody User user){
        if (user == null) {
            return null;
        }
        user.setId(id);
        userRepository.save(user);
        return user;
    }



    @Operation(summary = "Create a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "User created successfully",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Invalid user provided",
                    content = @Content),
    })
    @PostMapping(path = "/createUser")
    String createUser(@RequestBody User user){
        if (user == null || user.getName() == null || userRepository.existsByName(user.getName()) || user.getPassword() == null || user.getType() == 0 || user.getEmail() == null || user.getDOB() == null) {
            return failure;
        }
        userRepository.save(user);
        return success;
    }


    @Operation(summary = "Delete a given user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "User deleted successfully",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "User credentials could not be linked to user",
                    content = @Content),
    })
    //Deletes a user from the database, later will affect most of the other tables
    @DeleteMapping(path = "/users/deleteUser")
    String deleteUser(@RequestParam("name") String username, @RequestParam("password") String password){
        User temp = userRepository.findByName(username);
        if (temp != null && temp.getPassword().compareTo(password) == 0) {
            userRepository.deleteByName(username);
            return success;
        }
        return failure;
    }
}

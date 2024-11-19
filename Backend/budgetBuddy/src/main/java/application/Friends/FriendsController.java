package application.Friends;

import java.util.List;

import application.Collection.List.WishList.Wishlist;
import application.Users.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//import application.Messages.Message.Message;
//import application.Messages.Message.MessageRepository;

/**
 *
 * @author Caleb and Nate
 *
 */

@RestController
public class FriendsController {

    @Autowired
    FriendsRepository friendsRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @Operation(summary = "Gets everything from database",
            description = "Fetches all friends")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved friends",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Friends.class))),
    })
    @GetMapping(path = "/friends")
    List<Friends> getAllFriends(){
        return friendsRepository.findAll();
    }

    @Operation(summary = "Get one friend from database",
            description = "Fetches one friend associated with a given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved friend",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Friends.class))),
            @ApiResponse(responseCode = "404",
                    description = "friend not found for the ID",
                    content = @Content)
    })
    @GetMapping(path = "/friends/{id}")
    Friends getFriendById(@PathVariable int id){
        return friendsRepository.findById(id);
    }

    @Operation(summary = "Get all friends for a user",
            description = "Fetches all friends associated with a given user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved friends",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Friends.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "friends not found for the user",
                    content = @Content)
    })
    @GetMapping(path = "/friend")
    List<Friends> getFriendByUserId(@RequestParam int userId){
        return friendsRepository.findByUserId(userId);
    }

    @Operation(summary = "Add friend to a user",
            description = "Adds friend to the user and also for the friend user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added friend",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "friends not found for the user",
                    content = @Content)
    })
    @PostMapping(path = "/friends")
    String createFriend(@RequestBody Friends friend){
        List<Friends> friends = friendsRepository.findByUserId(friend.getUser().getId());
        if (friends == null) {
            return failure;
        }
        for(Friends person : friends) {
            if(person.getFriend().equals(friend.getFriend())) {
                return "{\"message\":\"Already friends\"}";
            }
        }
        friendsRepository.save(friend);
        friendsRepository.save(new Friends(friend.getUser(), friend.getFriend()));
        return success;
    }

    //You get an object array when getting the list of friends for the user so you should
    //be able to get the id for this
    @Operation(summary = "Deletes an friend from the user",
            description = "Deletes the friend associated with user and friend")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted friend from user",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Friend not found for either user or friend",
                    content = @Content)
    })
    @DeleteMapping(path = "/friends")
    String deleteFriend(@RequestParam("user") User user, @RequestParam("friend") User friend){
        List<Friends> userFriends = friendsRepository.findByUserId(user.getId());
        List<Friends> friendsFriends = friendsRepository.findByUserId(friend.getId());
        if(userFriends == null || friendsFriends == null) {
            return failure;
        }
        int deleteThisId = 0;
        for(Friends person : userFriends) {
            if(person.getFriend().getId() == friend.getId()) {
                deleteThisId = person.getId();
            }
        }
        friendsRepository.deleteById(deleteThisId);
        for(Friends person : friendsFriends) {
            if(person.getFriend().getId() == user.getId()) {
                deleteThisId = person.getId();
            }
        }
        friendsRepository.deleteById(deleteThisId);
        return success;
    }
}

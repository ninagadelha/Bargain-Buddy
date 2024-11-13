package application.Friends;

import java.util.List;

import application.Users.User;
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

    @GetMapping(path = "/friends")
    List<Friends> getAllFriends(){
        return friendsRepository.findAll();
    }

    @GetMapping(path = "/friends/{id}")
    Friends getFriendById(@PathVariable int id){
        return friendsRepository.findById(id);
    }

    @GetMapping(path = "/friend")
    List<Friends> getFriendByUserId(@RequestParam int userId){
        return friendsRepository.findByUserId(userId);
    }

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

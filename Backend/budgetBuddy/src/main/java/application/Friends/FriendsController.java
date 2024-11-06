package application.Friends;

import java.util.List;

import application.Friends.FriendsRepository;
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

//    @Autowired
//    MessageRepository messageRepository;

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

    @GetMapping(path = "/friends/{userId}")
    List<Friends> getFriendByUserId(@PathVariable int userId){
        return friendsRepository.findByUserId(userId);
    }

    @PostMapping(path = "/friends")
    String createFriend(@RequestBody Friends friend){
        List<Friends> friends = friendsRepository.findByUserId(friend.getUserId());
        if (friends == null) {
            return failure;
        }
        for(Friends person : friends) {
            if(person.getFriendId() == friend.getFriendId()) {
                return "{\"message\":\"Already friends\"}";
            }
        }
        friendsRepository.save(friend);
        friendsRepository.save(new Friends(friend.getFriendId(), friend.getUserId()));
        return success;
    }

    //You get an objectarray when getting the list of friends for the user so you should
    //be able to get the id for this
    @DeleteMapping(path = "/friends")
    String deleteFriend(@RequestParam("userId") int userId, @RequestParam("friendId") int friendId){
        List<Friends> userFriends = friendsRepository.findByUserId(userId);
        List<Friends> friendsFriends = friendsRepository.findByUserId(friendId);
        if(userFriends == null || friendsFriends == null) {
            return failure;
        }
        int deleteThisId = 0;
        for(Friends person : userFriends) {
            if(person.getFriendId() == friendId) {
                deleteThisId = person.getId();
            }
        }
        friendsRepository.deleteById(deleteThisId);
        for(Friends person : friendsFriends) {
            if(person.getFriendId() == userId) {
                deleteThisId = person.getId();
            }
        }
        friendsRepository.deleteById(deleteThisId);
        return success;
    }
}

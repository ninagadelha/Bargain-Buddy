package application.Friends;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import application.Users.User;

/**
 *
 * @author Caleb and Nate
 *
 */

@Entity
public class Friends {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int userId;
    private int friendId;

    public Friends(int userId , int friendId) {
        this.userId = userId;
        this.friendId = friendId;
    }

    public Friends() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getFriendId() {
        return friendId;
    }

    public void setFriendId(int friendId) {
        this.friendId = friendId;
    }
}

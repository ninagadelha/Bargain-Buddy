package application.Friends;

import application.Users.UserRepository;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import application.Users.User;
import org.springframework.beans.factory.annotation.Autowired;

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

    @ManyToOne
    @JoinColumn(name = "userId_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "friendId_id")
    private User friend;


    public Friends(User user , User friend) {
        this.user = user;
        this.friend = friend;
    }

    public Friends() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getFriend() {
        return friend;
    }

    public void setFriend(User friend) {
        this.friend = friend;
    }
}

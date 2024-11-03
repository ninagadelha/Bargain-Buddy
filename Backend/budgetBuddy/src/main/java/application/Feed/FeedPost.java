package application.Feed;

import application.Users.User;
import jakarta.persistence.*;

@Entity
public class FeedPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    //Can be NULL
    //If the user has added a shout-out to a retailer or selected the shopping location
    @ManyToOne
    @JoinColumn(name = "post_id")
    private FeedPost post;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User recipient;
}

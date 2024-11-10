package application.Posts.Feed;

import application.Posts.Post;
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
    private Post post;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User recipient;

    public FeedPost(){}

    public FeedPost(Post post, User user){
        this.post = post;
        this.recipient = user;
    }



    public Post getPost() {
        return post;
    }
    public void setPost(Post post) {
        this.post = post;
    }
    public User getRecipient() {
        return recipient;
    }
    public void setRecipient(User recipient) {
        this.recipient = recipient;
    }
}

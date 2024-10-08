package application.Posts;

import jakarta.persistence.*;
import application.Users.*;

import java.awt.*;

@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    //Either use remote server to store images, cloud storage, or convert images to byte arrays
    private String image;

    private String caption;

    //Can be NULL
    //If the user has added a shout-out to a retailer or selected the shopping location
    @ManyToOne
    @JoinColumn(name = "retailer_id")
    private User retailer;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author;

    //Doesn't have knowledge of captions so no field needed (like a list)
    public Post(String image, String caption, User retailer, User author) {
        this.image = image;
        this.caption = caption;
        this.retailer = retailer;
        this.author = author;
    }

    public Post(){}

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public String getCaption() {
        return caption;
    }
    public void setCaption(String caption) {
        this.caption = caption;
    }
    public User getRetailer() {
        return retailer;
    }
    public void setRetailer(User retailer) {
        this.retailer = retailer;
    }
    public User getAuthor() {
        return author;
    }
    public void setAuthor(User author) {
        this.author = author;
    }

}

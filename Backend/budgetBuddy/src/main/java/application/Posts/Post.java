package application.Posts;

import java.sql.Blob;
import jakarta.persistence.*;
import application.Users.*;

import java.awt.*;

@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    //Do we want to store them in the database
    @Lob
    private Blob image;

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
    public Post(Blob image, String caption, User author, User retailer) {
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
    public Blob getImage() {
        return image;
    }
    public void setImage(Blob image) {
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

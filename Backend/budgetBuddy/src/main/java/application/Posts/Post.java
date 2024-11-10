package application.Posts;

import java.io.File;
import java.sql.Blob;
import jakarta.persistence.*;
import application.Users.*;


import java.awt.*;
import java.sql.Time;

@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Lob
    private String imagePath;

    private String caption;

    private Time time;

    private int likes;

    //Can be NULL
    //If the user has added a shout-out to a retailer or selected the shopping location
    @ManyToOne
    @JoinColumn(name = "retailer_id")
    private User retailer;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author;

    //Doesn't have knowledge of captions so no field needed (like a list)
    public Post(String caption, User author, User retailer, Time time) {
        this.caption = caption;
        this.retailer = retailer;
        this.author = author;
        this.imagePath = "";
        this.time = time;
        this.likes = 0;
    }

    public Post(){}

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getImagePath() {
        return imagePath;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    public void setTime(Time time) {
        this.time = time;
    }
    public Time getTime() {return time;}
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
    public int getLikes() {
        return likes;
    }
    public void setLikes(int likes) {
        this.likes = likes;
    }
}

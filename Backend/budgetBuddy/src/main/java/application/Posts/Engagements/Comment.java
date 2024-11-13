package application.Posts.Engagements;

import application.Posts.Post;
import jakarta.persistence.*;

import java.sql.Time;

@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String content;

    @ManyToOne
    private Post post;

    public Comment(){

    }

    public Comment(String content, Post post) {
        this.content = content;
        this.post = post;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Post getPost(){
        return post;
    }
    public void setPost(Post post){
        this.post = post;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

}

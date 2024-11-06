package application.Users;

import application.Friends.Friends;
import application.Messages.Message.Message;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author Nate Couture and Caleb Hemmestead
 * 
 */ 

@Entity
public class User {

     /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    //How to protect this?
    private String password;
    private String location;
    private int type;
    private String email;
    private String DOB;
    private boolean isActive;

//    @OneToMany(cascade = CascadeType.ALL)
//    @JoinColumn(name = "friends")
//    private ArrayList<User> friends;

    /*
     * @OneToOne creates a relation between the current entity/table(Laptop) with the entity/table defined below it(User)
     * cascade is responsible propagating all changes, even to children of the class Eg: changes made to laptop within a user object will be reflected
     * in the database (more info : https://www.baeldung.com/jpa-cascade-types)
     * @JoinColumn defines the ownership of the foreign key i.e. the user table will have a field called laptop_id
     */
    //@OneToOne(cascade = CascadeType.ALL)


    public User(String name, String password, String email, int type, String DOB) {
        this.name = name;
        this.password = password;
        this.email = email;
        this.type = type;
        this.location = "";
        this.isActive = false;
        this.DOB = DOB;
//        this.friends = new ArrayList<>();
    }

    public User(){}
    // =============================== Getters and Setters for each field ================================== //
//    public ArrayList<User> getFriends() {
//        return friends;
//    }
//
//    public void addFriend(User user){
//        this.friends.add(user);
//    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getPassword(){
        return this.password;
    }

    public String getEmail(){
        return email;
    }

    public void setEmailId(String email){
        this.email = email;
    }

    public String getLocation(){
        return location;
    }

    public void setLocation(String location){
        this.location = location;
    }

    public int getType(){
        return type;
    }

    public void setType(int type){
        this.type = type;
    }

    public String getDOB(){return DOB;}

    public void setDOB(String DOB){this.DOB = DOB;}

    public boolean getIsActive(){return isActive;}

    public void setIsActive(boolean isActive){this.isActive = isActive;}

    public void setEmail(String email) {
        this.email = email;
    }

    public Friends addFriend(User friend) {
        return new Friends(this.getId(), friend.getId());
    }
}

//package application.Relationship;
//
////Not sure if all of these necessary but some included in tutorials
//import jakarta.persistence.*;
//import application.Users.User;
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//
//
////Must protect against bidirectional friendship repeated twice
////!!Relationships model a relationship between two users. If there is none, then there exist no modeling Relationship
//@Entity
//public class Relationship{
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//
//    private Type type;
//
//    //Cascade type unclear as of now
//    @ManyToOne
//    @JoinColumn(name = "userOne_id")
//    private User userOne;
//
//    //vs cascade type (none vs all)
//
//    //Cascade type unclear as of now
//    @ManyToOne
//    @JoinColumn(name = "userTwo_id")
//    private User userTwo;
//
//    //Used automatically if constructor has arguments
//    //Should the constructor handle input error
//    //Such as a repeat friendship
//
//    //Empty constructor
//    public Relationship(){}
//
//    public Relationship(User userOne, User userTwo, Type type) {
//        //!!Id is generated
//        //!!Error checking here (redundancy if our arguments are already checked)
//        this.type = type;
//        if (userOne.getId() <= userTwo.getId()) {
//            this.userOne = userOne;
//            this.userTwo = userTwo;
//        } else {
//            this.userOne = userTwo;
//            this.userTwo = userOne;
//        }
//    }
//
//    //Probably the most important method here: write this well, should shift type accordinging to updata information
//    public void updateType() {
//
//    }
//
//    //Invariant here: userOne ALWAYS has smaller user_id than userTwo
//    public User getUserOne() {
//        return userOne;
//    }
//    public User getUserTwo(){
//        return userTwo;
//    }
//
//    //Not sure about the usefullness of these
//    public void setUserOne(User userOne){
//        this.userOne = userOne;
//    }
//    public void setUserTwo(User userTwo){
//        this.userTwo = userTwo;
//    }
//}

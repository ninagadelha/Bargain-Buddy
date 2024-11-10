package application.Messages.ChatRoom;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import application.Messages.Message.Message;
import application.Users.User;
/**
 *
 * @author Caleb and Nate
 *
 */

@Entity
public class ChatRoom {
    /*
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "sender")
    private User sender;

    @ManyToOne
    @JoinColumn(name = "recipient")
    private User recipient;

    private int serverId;
    private int associatedId;
    private String groupName;
    private boolean isGroupChat;
    private int joined;
    /*
     * @OneToOne creates a relation between the current entity/table(Laptop) with the entity/table defined below it(User)
     * cascade is responsible propagating all changes, even to children of the class Eg: changes made to laptop within a user object will be reflected
     * in the database (more info : https://www.baeldung.com/jpa-cascade-types)
     * @JoinColumn defines the ownership of the foreign key i.e. the user table will have a field called laptop_id
     */
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "messages")
    private List<Message> messages;

    public ChatRoom(User sender, User recipient) {
        this.sender = sender;
        this.recipient = recipient;
        this.messages = new ArrayList<>();
        this.groupName = "Conversation with " + recipient.getName();
        this.isGroupChat = false;
        this.joined = 0;
    }

    public ChatRoom(String groupName) {
        this.groupName = groupName;
        this.isGroupChat = true;
        this.joined = 0;
    }

    public ChatRoom() {
        this.messages = new ArrayList<>();
    }

    public int getJoined() {
        return joined;
    }

    public void setJoined(int joined) {
        this.joined = joined;
    }

    public boolean isGroupChat() {
        return isGroupChat;
    }
    public void setGroupChat(boolean groupChat) {
        isGroupChat = groupChat;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public int getServerId() {
        return serverId;
    }

    public void setServerId(int serverId) {
        this.serverId = serverId;
    }

    public void setAssociatedId(int associatedId) {
        this.associatedId = associatedId;
    }

    public int getAssociatedId() {
        return associatedId;
    }

    public User getRecipient() {
        return recipient;
    }

    public void setRecipient(User recipient) {
        this.recipient = recipient;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public boolean getSenderActive() {
        return this.sender.getIsActive();
    }

    public boolean getRecipientActive() {
        return this.recipient.getIsActive();
    }

    public int getChatId(){
        return this.id;
    }

    public void setChatId(int id){
        this.id = id;
    }

    public List<Message> getMessages(){
        return this.messages;
    }

    public void setMessages(ArrayList<Message> messages){
        this.messages = messages;
    }

    public void addMessage(Message message){
        this.messages.add(message);
    }

    public void deleteMessage(Message message){
        this.messages.remove(message);
    }

    //TODO
//    public void editMessage(Message message){
//        this.messages.set(this.messages.indexOf(message), message);
//    }

    public String getSenderName(){
        return this.sender.getName();
    }

    public String getRecipientName(){
        return this.recipient.getName();
    }

    //TODO
//    public Image getSenderProfilePicture(){
//        return this.sender.getProfilePicture();
//    }
//
//    public Image getRecipientProfilePicture(){
//        return this.recipient.getProfilePicture();
//    }

}

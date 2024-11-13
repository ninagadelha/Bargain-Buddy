package application.Posts;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;

//DTO used for sending post data in response to request
//No need to set anything besides the file, all else is final upon creation
//PostDTO as of this moment does not contain a time reference
public class PostDTO {

    private final int id;
    private final String caption;
    private final int authorId;
    private final int retailerId;
    private String image;

    public PostDTO(int id, String caption, int authorId, int retailerId) {
        this.id = id;
        this.caption = caption;
        this.authorId = authorId;
        this.retailerId = retailerId;
        image = "";
    }

    public void setBase64(File file){
        try {
            byte[] fileContent = Files.readAllBytes(file.toPath());
            this.image = Base64.getEncoder().encodeToString(fileContent);
        } catch (IOException e) {
            this.image = "";
        }
    }
    public String getImage(){return image;}
    public int getId() {return this.id;}
    public String getCaption() {return this.caption;}
    public int getAuthorId() {return this.authorId;}
    public int getRetailerId() {return this.retailerId;}
}

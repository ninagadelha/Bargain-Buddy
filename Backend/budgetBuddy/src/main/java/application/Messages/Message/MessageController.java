package application.Messages.Message;

import java.util.List;

import application.Messages.ChatRoom.ChatRoom;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Caleb and Nate
 *
 */

@RestController
public class MessageController {

    @Autowired
    MessageRepository messageRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @Operation(summary = "Get all messages",
            description = "Fetches all messages")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved messages",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Message.class))),
    })
    @GetMapping(path = "/messages")
    List<Message> getAllMessages(){
        return messageRepository.findAll();
    }

    @Operation(summary = "Gets a specific message from database",
            description = "Fetches message associated with a given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved message",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Message.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Message not found for the ID",
                    content = @Content)
    })
    @GetMapping(path = "/messages/{id}")
    Message getLaptopById(@PathVariable int id){
        return messageRepository.findById(id);
    }

    @Operation(summary = "Add message",
            description = "Adds message")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added message",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content)
    })
    @PostMapping(path = "/messages")
    String createMessage(@RequestBody Message message){
        if (message == null)
            return failure;
        messageRepository.save(message);
        return success;
    }

    @Operation(summary = "Updates a message",
            description = "Changes elements in a message")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully changed message",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Message not found for the ID",
                    content = @Content)
    })
    @PutMapping(path = "/messages/{id}")
    Message updateMessage(@PathVariable int id, @RequestBody Message request){
        Message message = messageRepository.findById(id);
        if(message == null)
            return null;
        messageRepository.save(request);
        return messageRepository.findById(id);
    }

    @Operation(summary = "Deletes a message",
            description = "Deletes a message")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted message",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Message not found for the ID",
                    content = @Content)
    })
    @DeleteMapping(path = "/messages/{id}")
    String deleteMessage(@PathVariable int id){
        messageRepository.deleteById(id);
        return success;
    }
}


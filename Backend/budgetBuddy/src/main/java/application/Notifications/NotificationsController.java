package application.Notifications;

import java.util.List;

import application.Messages.ChatRoom.ChatRoom;
import application.Messages.Message.Message;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//import application.Messages.Message.Message;
//import application.Messages.Message.MessageRepository;

/**
 *
 * @author Caleb and Nate
 *
 */

@RestController
public class NotificationsController {

    @Autowired
    NotificationsRepository notificationsRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @Operation(summary = "Get all Notifications",
            description = "Fetches all notifications")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved notifications",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Notifications.class))),
    })
    @GetMapping(path = "/notifications")
    List<Notifications> getAllNotifications(){
        return notificationsRepository.findAll();
    }

    @Operation(summary = "Gets a specific notification from database",
            description = "Fetches notification associated with a given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved notification",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Notifications.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Notification not found for the ID",
                    content = @Content)
    })
    @GetMapping(path = "/notifications/{id}")
    Notifications getNotificationById(@PathVariable int id){
        return notificationsRepository.findById(id);
    }

    @Operation(summary = "Get all notifications for a user",
            description = "Fetches all notifications associated with a given user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved notifications",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Notifications.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Notifications not found for the user",
                    content = @Content)
    })
    @GetMapping(path = "/notification")
    List<Notifications> getNotificationsByUserId(@RequestParam int userId){
        return notificationsRepository.findByUserId(userId);
    }

    @Operation(summary = "Updates a notification",
            description = "Changes elements in a notification")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully changed notification",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Notification not found for the ID",
                    content = @Content)
    })
    @PutMapping(path = "/notifications")
    String changeNotificationById(@RequestParam int id){
        Notifications noti = notificationsRepository.findById(id);
        if(noti == null){
            return failure;
        }
        noti.setRead(true);
        notificationsRepository.save(noti);
        return success;
    }

    @Operation(summary = "Add Notificaton",
            description = "Adds Notification associated with a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added notification",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content)
    })
    @PostMapping(path = "/notifications")
    String createNotification(@RequestBody Notifications notifications){
        if(notifications == null) {
            return failure;
        }
        notificationsRepository.save(notifications);
        return success;
    }

    @Operation(summary = "Deletes a notification",
            description = "Deletes a notification")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted notification",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Notification not found for the ID",
                    content = @Content)
    })
    @DeleteMapping(path = "/notifications/{id}")
    String deleteNotification(@PathVariable int id){
        notificationsRepository.deleteById(id);
        return success;
    }
}

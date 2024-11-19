package application.Collection.RetailerInventory;

import application.Collection.Items.Item;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RetailerInventoryController  {

    @Autowired
    private RetailerRepository retailerRepository;


    @Operation(summary = "Get all items owned by a retailer",
            description = "Fetches all items associated with a given user that is a retailer")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = RetailerItem.class))),
            @ApiResponse(responseCode = "404",
                    description = "User not found",
                    content = @Content)
    })
    @GetMapping(path = "/retailerInventory")
    List<RetailerItem> getInventory(@RequestParam int userId) {
        return retailerRepository.findAllByUserId(userId);
    }



    @Operation(summary = "Add a new item to retailers inventory")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added item to retailer inventory",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = RetailerItem.class))),
            @ApiResponse(responseCode = "400",
                    description = "Invalid input",
                    content = @Content)
    })
    @PostMapping(path = "/retailerInventory/add")
    RetailerItem addItem(@RequestBody RetailerItem retailerItem) {
        retailerRepository.save(retailerItem);
        return retailerItem;
    }


    @Operation(summary = "Updates the stock of an item",
              description = "Decrements the stock of an item by one, but does not allow it to go below zero")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully updated item count"),
            @ApiResponse(responseCode = "400",
                    description = "Item input invalid or stock already at 0",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Item not found",
                    content = @Content)
    })
    @PutMapping(path = "/retailerInventory/decrease")
    void decrementItem(@RequestBody RetailerItem item){
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        if (!(retItem.getStock() <= 0)){
            retItem.setStock(retItem.getStock() - 1);
            retailerRepository.save(retItem);
        }
    }


    @Operation(summary = "Sets the stock of an item",
            description = "Sets the stock of an item with a new quantity")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully updated item count"),
            @ApiResponse(responseCode = "400",
                    description = "Item input invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Item not found",
                    content = @Content)
    })
    @PutMapping(path = "retailerInventory/setStock")
    void setStock(@RequestBody RetailerItem item, @RequestParam int stock) {
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        retItem.setStock(stock);
        retailerRepository.save(retItem);
    }


    @Operation(summary = "Updates the stock of an item",
            description = "Increments the stock of an item by one")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully updated item count"),
            @ApiResponse(responseCode = "400",
                    description = "Item input invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Item not found",
                    content = @Content)
    })
    @PutMapping(path = "retailerInventory/increase")
    void incrementItem(@RequestBody RetailerItem item) {
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        retItem.setStock(retItem.getStock() + 1);
        retailerRepository.save(retItem);
    }

    @Operation(summary = "Deletes an item",
            description = "Deletes an item from retailer inventory")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted item"),
            @ApiResponse(responseCode = "400",
                    description = "Invalid item input",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Item not found",
                    content = @Content)
    })
    @DeleteMapping(path = "retailerInventory/remove")
    void deleteItem(@RequestBody RetailerItem item) {
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        retailerRepository.delete(retItem);
    }

}

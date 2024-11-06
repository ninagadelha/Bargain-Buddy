package application.Collection.RetailerInventory;

import application.Collection.Items.Item;
import application.Collection.RetailerInventory.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RetailerInventoryController  {

    @Autowired
    private RetailerRepository retailerRepository;

    @GetMapping(path = "/retailerInventory")
    List<RetailerItem> getInventory(@RequestParam int userId) {
        return retailerRepository.findAllByRetailerId(userId);
    }

    //Must pass a product in a nested JSON area
    @PostMapping(path = "/retailerInventory/add")
    RetailerItem addItem(@RequestBody RetailerItem retailerItem) {
        retailerRepository.save(retailerItem);
        return retailerItem;
    }

    @PutMapping
    void decrementItem(@RequestParam Item item){
        RetailerItem retItem = retailerRepository.findItemByItem(item);
        retItem.setCount(retItem.getCount() - 1);
        retailerRepository.save(retItem);
    }

    @PutMapping
    void incrementItem(@RequestParam Item item) {
        RetailerItem retItem = retailerRepository.findItemByItem(item);
        retItem.setCount(retItem.getCount() + 1);
        retailerRepository.save(retItem);
    }


    @DeleteMapping
    void deleteItem(@RequestParam Item item) {
        RetailerItem retItem = retailerRepository.findItemByItem(item);
        retailerRepository.delete(retItem);
    }

}

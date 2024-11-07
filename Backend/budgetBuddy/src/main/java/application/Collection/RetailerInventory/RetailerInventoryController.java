package application.Collection.RetailerInventory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RetailerInventoryController  {

    @Autowired
    private RetailerRepository retailerRepository;

    @GetMapping(path = "/retailerInventory")
    List<RetailerItem> getInventory(@RequestParam int userId) {
        return retailerRepository.findAllByUserId(userId);
    }

    //Must pass a product in a nested JSON area
    @PostMapping(path = "/retailerInventory/add")
    RetailerItem addItem(@RequestBody RetailerItem retailerItem) {
        retailerRepository.save(retailerItem);
        return retailerItem;
    }

    @PutMapping(path = "/retailerInventory/decrease")
    void decrementItem(@RequestBody RetailerItem item){
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        if (!(retItem.getStock() <= 0)){
            retItem.setStock(retItem.getStock() - 1);
            retailerRepository.save(retItem);
        }
    }

    @PutMapping(path = "retailerInventory/setStock")
    void setStock(@RequestBody RetailerItem item, @RequestParam int stock) {
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        retItem.setStock(stock);
        retailerRepository.save(retItem);
    }

    @PutMapping(path = "retailerInventory/increase")
    void incrementItem(@RequestBody RetailerItem item) {
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        retItem.setStock(retItem.getStock() + 1);
        retailerRepository.save(retItem);
    }

    @DeleteMapping(path = "retailerInventory/remove")
    void deleteItem(@RequestBody RetailerItem item) {
        RetailerItem retItem = retailerRepository.findItemById(item.getId());
        retailerRepository.delete(retItem);
    }

}

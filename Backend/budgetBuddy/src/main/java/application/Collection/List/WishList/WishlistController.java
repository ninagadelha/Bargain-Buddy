package application.Collection.List.WishList;

import application.Collection.Items.Item;
import application.Collection.Items.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//deleting item from items is akin to deleting the item from the wishlist ex: wishlist <- item
//Code may not be completely decoupled post-transfer
@RestController
public class WishlistController {

    @Autowired
    WishlistRepository wishlistRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @Autowired
    private ItemRepository itemsRepository;

    @GetMapping(path = "/wishlist")
    Wishlist getWishlist(@RequestParam int userId) {
        return wishlistRepository.findByUserId(userId).get(0);
    }

    @GetMapping(path = "/wishlists")
    List<Wishlist> getAllWishlists() {
        return wishlistRepository.findAll();
    }

    @GetMapping(path = "/wishlist/{id}")
    Wishlist getWishlistById(@PathVariable int id) {
        return wishlistRepository.findById(id);
    }

    @PostMapping(path = "/wishlist/add")
    String addItem(@RequestBody Item item){
        if(item == null)
            return failure;
        itemsRepository.save(item);
        Wishlist wishlist = wishlistRepository.findByUserId(item.getUserId()).get(0);
        if(wishlist == null)
            return failure;
        int total = wishlist.getTotal() + item.getPrice();
        wishlist.setTotal(total);
        wishlistRepository.save(wishlist);
        return success;
    }

    @PostMapping(path = "/wishlist")
    String createWishlist(@RequestBody Wishlist wishlist) {
        if (wishlist == null)
            return failure;
        wishlistRepository.save(wishlist);
        return success;
    }

    @PutMapping(path = "/wishlist/{id}")
    Wishlist updateWishlist(@PathVariable int id, @RequestBody Wishlist request) {
        Wishlist wishlist = wishlistRepository.findById(id);
        if (wishlist == null)
            return null;
        request.setId(id);
        wishlistRepository.save(request);
        return wishlistRepository.findById(id);
    }


    @DeleteMapping(path = "/wishlists/delete/{id}")
    String deleteItem(@PathVariable int id){
        Item item = itemsRepository.findById(id);
        if(item == null)
            return failure;
        Wishlist wishlist = wishlistRepository.findByUserId(item.getUserId()).get(0);
        if(wishlist == null)
            return failure;
        int total = wishlist.getTotal() - item.getPrice();
        wishlist.setTotal(total);
        wishlistRepository.save(wishlist);
        itemsRepository.deleteById(id);
        return success;
    }

    @DeleteMapping(path = "/wishlist/{id}")
    String deleteWishlist(@PathVariable int id) {
        Wishlist wishlist = wishlistRepository.findById(id);
        List<Item> items = itemsRepository.findByUserId(wishlist.getUserId());
        for(Item item : items) {
            itemsRepository.deleteById(item.getId());
        }
        wishlistRepository.deleteById(id);
        return success;
    }

}

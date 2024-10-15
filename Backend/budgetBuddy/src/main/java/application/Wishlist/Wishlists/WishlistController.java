package application.Wishlist.Wishlists;

import application.Wishlist.Items.Items;
import application.Wishlist.Items.ItemsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class WishlistController {

    @Autowired
    WishlistRepository wishlistRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";
    @Autowired
    private ItemsRepository itemsRepository;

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

    @DeleteMapping(path = "/wishlist/{id}")
    String deleteWishlist(@PathVariable int id) {
        Wishlist wishlist = wishlistRepository.findById(id);
        List<Items> items = itemsRepository.findByUserId(wishlist.getUserId());
        for(Items item : items) {
            itemsRepository.deleteById(item.getId());
        }
        wishlistRepository.deleteById(id);
        return success;
    }
}

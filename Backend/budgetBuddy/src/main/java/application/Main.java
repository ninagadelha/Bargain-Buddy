package application;

import application.Friends.Friends;
import application.Friends.FriendsRepository;
import application.Notifications.Notifications;
import application.Notifications.NotificationsRepository;
import application.Wishlist.Items.Items;
import application.Wishlist.Items.ItemsRepository;
import application.Wishlist.Wishlists.Wishlist;
import application.Wishlist.Wishlists.WishlistRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import application.Users.User;
import application.Users.UserRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@SpringBootApplication
@EnableJpaRepositories
class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    // Create 3 users with their machines
    /**
     *
     * @param userRepository repository for the User entity
     * Creates a commandLine runner to enter dummy data into the database
     * As mentioned in User.java just associating the Laptop object with the User will save it into the database because of the CascadeType
     */
    @Bean
    CommandLineRunner initUser(UserRepository userRepository, ItemsRepository itemsRepository, WishlistRepository wishlistRepository, FriendsRepository friendsRepository, NotificationsRepository notificationsRepository) {
        return args -> {
            User user1 = new User("John", "WACKY", "john@media.com", 1, "12/09/2003");
            User user2 = new User("Nate", "MIKEY", "natecoutre@gmail.com", 2, "10011999");
            User user3 = new User("Sushi", "WOO", "sushiwoo@yahoo.com", 2, "120941987");
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

            User testUser1 = new User("Nina", "ABCD", "ninaisawesome@gmail.com", 1, "05/16/2003");
            userRepository.save(testUser1);
            int userId = testUser1.getId();
//            (String item, int price, int userId)
            Items item1 = new Items("cookies", 100, userId, "food");
            Items item2 = new Items("shoes", 50, userId, "clothes", "today");
            Items item3 = new Items("bang energy", 2000, userId, "food");
            Items item4 = new Items("cotton candy", 500, userId, "food");
            itemsRepository.save(item1);
            itemsRepository.save(item2);
            itemsRepository.save(item3);
            itemsRepository.save(item4);
            Wishlist wish1 = new Wishlist("Nina's Wishes", userId);
            int total = item1.getPrice() + item2.getPrice() + item3.getPrice() + item4.getPrice();
            wish1.setTotal(total);
            wishlistRepository.save(wish1);


            User testUser2 = new User("Caleb", "DCBA", "cihem@gmail.com", 1, "12/05/1996");
            userRepository.save(testUser2);
            userId = testUser2.getId();
//            (String item, int price, int userId)
            Items item5 = new Items("banana", 10, userId, "food", "today");
            Items item6 = new Items("phone", 50, userId, "toy", "today");
            Items item7 = new Items("star", 2000, userId, "toy", "today");
            Items item8 = new Items("lamborghini", 5000000, userId, "vehicle");
            itemsRepository.save(item5);
            itemsRepository.save(item6);
            itemsRepository.save(item7);
            itemsRepository.save(item8);
            Wishlist wish2 = new Wishlist("Caleb's Wishes", userId);
            total = item5.getPrice() + item6.getPrice() + item7.getPrice() + item8.getPrice();
            wish2.setTotal(total);
            wishlistRepository.save(wish2);

<<<<<<< Updated upstream
            friendsRepository.save(testUser2.addFriend(testUser1));
            friendsRepository.save(testUser2.addFriend(user2));
            friendsRepository.save(testUser2.addFriend(user3));

            //0 for friend request, 1 for new message, 2 for likes, 3 for post
            Notifications noti = new Notifications(testUser2.getId());
            notificationsRepository.save(noti.addNotification(0));
            notificationsRepository.save(noti.addNotification(1));
            notificationsRepository.save(noti.addNotification(2));
            notificationsRepository.save(noti.addNotification(3));
            notificationsRepository.save(noti.addNotification(4));
            notificationsRepository.save(noti.addNotification(1));
            notificationsRepository.save(noti.addNotification(2));

            noti = new Notifications(testUser1.getId());
            notificationsRepository.save(noti.addNotification(0));
            notificationsRepository.save(noti.addNotification(2));
            notificationsRepository.save(noti.addNotification(2));
            notificationsRepository.save(noti.addNotification(2));
=======
            //0 for friend request, 1 for new message, 2 for likes, 3 for post
//            Notifications noti = new Notifications(testUser2.getId());
//            notificationsRepository.save(noti.addNotification(0));
//            notificationsRepository.save(noti.addNotification(1));
//            notificationsRepository.save(noti.addNotification(2));
//            notificationsRepository.save(noti.addNotification(3));
//            notificationsRepository.save(noti.addNotification(4));
//            notificationsRepository.save(noti.addNotification(1));
//            notificationsRepository.save(noti.addNotification(2));
//
//            noti = new Notifications(testUser1.getId());
//            notificationsRepository.save(noti.addNotification(0));
//            notificationsRepository.save(noti.addNotification(2));
//            notificationsRepository.save(noti.addNotification(2));
//            notificationsRepository.save(noti.addNotification(2));
>>>>>>> Stashed changes
        };
      }

}

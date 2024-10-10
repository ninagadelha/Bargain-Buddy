package application;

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
    CommandLineRunner initUser(UserRepository userRepository) {
        return args -> {
//            User user1 = new User("John", "WACKY", "john@media.com", 1, 12092003);
//            User user2 = new User("Nate", "MIKEY", "natecoutre@gmail.com", 2, 10011999);
//            User user3 = new User("Sushi", "WOO", "sushiwoo@yahoo.com", 2, 120941987);
//            userRepository.save(user1);
//            userRepository.save(user2);
//            userRepository.save(user3);
        };
      }

}

package application.Posts;

import application.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ProductRepository extends JpaRepository<Post, Long> {
    Post findById(int id);

    List<Post> findAllByAuthor(User user);

    List<Post> findAllByCaption(String caption);

    List<Post> findAllByRetailer(User user);

    //Purpose of transactional?
    @Transactional
    void deleteById(int id);

    void deleteAllByAuthor(User user);

    //void deleteAllByAuthorName(String name);
}

package application.Posts;

import application.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    Post findById(int id);

    List<Post> findAllByAuthorId(int id);

    @Query("SELECT p.author FROM Post p WHERE p.id = :postId")
    User findAuthorByPostId(int postId);

    List<Post> findAllByCaption(String caption);

    List<Post> findAllByRetailer(User user);

    boolean existsPostById(int id);

    //Purpose of transactional?
    @Transactional
    void deleteById(int id);

    void deleteAllByAuthor(User user);
}

package application.Posts.Feed;

import application.Posts.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

//For now don't worry about cleaning a users feed ever
@Repository
public interface FeedRepository extends JpaRepository<FeedPost, Long>
{
    //Returns feed (list of post ids) for specific user by finding all feed objects marked for said user
    @Query("SELECT fp.post FROM FeedPost fp WHERE fp.recipient.id = :userId")
    List<Post> findAllPostsByRecipientId(int userId);

    List<FeedPost> findAllFeedPostByPostId(int postId);

//    @Transactional
//    void deleteAllByUserId(int userId);

    @Transactional
    void deleteByPostId(int postId);

    @Transactional
    void deleteAllByPostId(int postId);
}

package application.Posts.Engagements;

import application.Posts.Feed.FeedPost;
import application.Posts.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    //Returns feed (list of post ids) for specific user by finding all feed objects marked for said user

    List<Comment> findCommentsByPostId(int postId);

    @Transactional
    void deleteById(int commentId);

    @Transactional
    void deleteAllByPostId(int postId);
}

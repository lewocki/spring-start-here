package pl.lewocki.repositories;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import pl.lewocki.model.Comment;

@Repository
public class DbCommentRepository implements CommentRepository {

    @Override
    public void storeComment(Comment comment) {
        System.out.println("Storing comment: " + comment.getText());
    }
}

package pl.lewocki.repositories;

import pl.lewocki.model.Comment;

public interface CommentRepository {

    void storeComment(Comment comment);
}

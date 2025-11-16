package pl.lewocki.proxies;

import pl.lewocki.model.Comment;

public interface CommentNotificationProxy {

    void sendComment(Comment comment);
}

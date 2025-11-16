package pl.lewocki.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import pl.lewocki.model.Comment;
import pl.lewocki.proxies.CommentNotificationProxy;
import pl.lewocki.repositories.CommentRepository;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    private final CommentNotificationProxy commentNotificationProxy;

    public CommentService(CommentRepository commentRepository,
                          @Qualifier("PUSH") CommentNotificationProxy commentNotificationProxy) {
        this.commentNotificationProxy = commentNotificationProxy;
        this.commentRepository = commentRepository;
    }

    public void publishComment(Comment comment) {
        System.out.println("commentService");
        commentRepository.storeComment(comment);
        commentNotificationProxy.sendComment(comment);
    }


}

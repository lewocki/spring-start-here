package pl.lewocki.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import pl.lewocki.model.Comment;
import pl.lewocki.proxies.CommentNotificationProxy;
import pl.lewocki.repositories.CommentRepository;

@Service
public class CommentService2 {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    @Qualifier("EMAIL")
    private CommentNotificationProxy commentNotificationProxy;

    public void publishComment(Comment comment) {
        System.out.println("commentService2");
        commentRepository.storeComment(comment);
        commentNotificationProxy.sendComment(comment);
    }


}

package pl.lewocki.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pl.lewocki.proxies.CommentNotificationProxy;
import pl.lewocki.repositories.CommentRepository;
import pl.lewocki.repositories.DbCommentRepository;
import pl.lewocki.proxies.EmailCommentNotificationProxy;
import pl.lewocki.services.CommentService;

@Configuration
public class ProjectConfiguration3 {

    @Bean
    public CommentRepository commentRepository() {
        return new DbCommentRepository();
    }

    @Bean
    public CommentNotificationProxy commentNotificationProxy() {
        return new EmailCommentNotificationProxy();
    }

    @Bean
    public CommentService commentService(CommentRepository commentRepository, CommentNotificationProxy commentNotificationProxy) {
        return new CommentService(commentRepository, commentNotificationProxy);
    }
}

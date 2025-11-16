package pl.lewocki.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import pl.lewocki.config.ProjectConfiguration2;
import pl.lewocki.config.ProjectConfiguration3;
import pl.lewocki.model.Comment;
import pl.lewocki.services.CommentService;
import pl.lewocki.services.CommentService2;

public class MainWithSpring {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfiguration2.class);
        System.out.println("======= config with @ComponentScan annotation =======");
        var comment = new Comment();
        comment.setAuthor("Wadim");
        comment.setText("Test comment?");

        var commentService = context.getBean(CommentService.class);
        commentService.publishComment(comment);

        System.out.println("======= config with @Autowired fields =======");

        var commentService2 = context.getBean(CommentService2.class);

        commentService2.publishComment(comment);

        System.out.println("======= config with @Bean annotation ========");

        var context3 = new AnnotationConfigApplicationContext(ProjectConfiguration3.class);

        var commentService3 = context3.getBean(CommentService.class);
        commentService3.publishComment(comment);
    }
}

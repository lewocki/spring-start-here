package pl.lewocki;

import pl.lewocki.beans.Dog;
import pl.lewocki.beans.Parrot;
import pl.lewocki.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        System.out.println(context.getBean(Parrot.class).getName());
        System.out.println(context.getBean("miki", Parrot.class).getName());
        System.out.println(context.getBean("riki", Parrot.class).getName());

        System.out.println(context.getBean("hello"));
        System.out.println(context.getBean(String.class));
        System.out.println(context.getBean("ten"));
        System.out.println(context.getBean(Integer.class));

        System.out.println(context.getBean(Dog.class).getName() + ", " + context.getBean(Dog.class).getAge());

        // ===

        Parrot x = new Parrot();
        x.setName("Bobo");

        Supplier<Parrot> parrotSupplier = () -> x;

        context.registerBean("parrot1", Parrot.class, parrotSupplier);

        System.out.println(context.getBean("parrot1", Parrot.class).getName());
    }
}

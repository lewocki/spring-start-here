package pl.lewocki;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import pl.lewocki.bean.Parrot3;
import pl.lewocki.bean.Person3;
import pl.lewocki.config.ProjectConfig;

public class Main {

    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);


        Parrot3 parrot = context.getBean("parrot3", Parrot3.class);
        System.out.println("Parrot: " + parrot.getName());

        Person3 person = context.getBean(Person3.class);
        System.out.println(person);

        System.out.println(" === ===== ===== ");

        var kiki = context.getBean("kiki", Person3.class);

        System.out.println(kiki);


        System.out.println(" === ===== ===== ");

        var john = context.getBean("john", Person3.class);

        System.out.println(john);

    }
}
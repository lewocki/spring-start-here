package pl.lewocki.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import pl.lewocki.bean.Cat3;
import pl.lewocki.bean.Parrot3;
import pl.lewocki.bean.Person3;

@Configuration
@ComponentScan(basePackages = "pl.lewocki.bean")
public class ProjectConfig {

    @Bean(name = "kiki")
    public Person3 person(@Qualifier("miki") Parrot3 parrot, @Qualifier("ru") Cat3 cat) {
        Person3 p = new Person3();
        p.setName("Kiki");
        p.setParrot(parrot);
        p.setCat(cat);
        return p;
    }

    @Bean(value = "john")
    public Person3 person2(@Qualifier("miki") Parrot3 parrot) {
        Person3 j = new Person3();
        j.setName("John");
        j.setParrot(parrot);
        return j;
    }

    @Bean(name = "ru")
    public Cat3 car() {
        Cat3 cat = new Cat3();
        cat.setName("ru-ru");
        return cat;
    }

    @Bean(name = "miki")
    public Parrot3 parrotMiki() {
        Parrot3 p = new Parrot3();
        p.setName("Miki");
        return p;
    }
}

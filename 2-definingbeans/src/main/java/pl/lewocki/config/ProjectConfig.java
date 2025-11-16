package pl.lewocki.config;

import org.springframework.context.annotation.ComponentScan;
import pl.lewocki.beans.Parrot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "pl.lewocki.beans")
public class ProjectConfig {

    @Bean
    @Primary
     Parrot parrot1() {
        Parrot p = new Parrot();
        p.setName("Koko");
        return  p;
    }

    @Bean(value = "miki")
    Parrot parrot2() {
        Parrot p = new Parrot();
        p.setName("Miki");
        return  p;
    }

    @Bean("riki")
    Parrot parrot3() {
        Parrot p = new Parrot();
        p.setName("Riki");
        return  p;
    }

    @Bean
    String hello() {
        return "Hello!";
    }

    @Bean
    Integer ten() {
        return 10;
    }
}

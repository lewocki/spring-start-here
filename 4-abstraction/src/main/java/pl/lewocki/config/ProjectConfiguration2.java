package pl.lewocki.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"pl.lewocki.repositories", "pl.lewocki.proxies", "pl.lewocki.services"})
public class ProjectConfiguration2 {

}

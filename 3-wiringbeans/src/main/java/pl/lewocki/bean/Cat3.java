package pl.lewocki.bean;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Cat3 {

    private String name = "Kissa";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Cat3{" +
                "name='" + name + '\'' +
                '}';
    }
}

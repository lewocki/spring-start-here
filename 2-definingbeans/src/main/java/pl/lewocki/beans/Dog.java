package pl.lewocki.beans;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class Dog {

    private String name;
    private int age;

    @PostConstruct
    public void init() {
        this.name = "Charley";
        this.age = 5;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}


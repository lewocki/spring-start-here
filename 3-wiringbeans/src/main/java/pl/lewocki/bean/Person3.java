package pl.lewocki.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Person3 {

    private String name = "Ella";

    private Parrot3 parrot3;

    private Cat3 cat;

    @Autowired
    public Person3(Cat3 cat, Parrot3 parrot) {
        this.cat = cat;
        this.parrot3 = parrot;
    }

    public Person3() {
        System.out.println("create Person");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Parrot3 getParrot() {
        return parrot3;
    }

    public void setParrot(Parrot3 parrot) {
        this.parrot3 = parrot;
    }

    public Cat3 getCat() {
        return cat;
    }

    public void setCat(Cat3 cat) {
        this.cat = cat;
    }

    @Override
    public String toString() {
        return "Person3{" +
                "name='" + name + '\'' +
                ", parrot=" + parrot3 +
                ", cat=" + cat +
                '}';
    }
}

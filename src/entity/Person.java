package entity;

import static utility.generateAutoId.generatePersonId;

public class Person {
    private int id;
    private String name;
    private String location;

    public Person(String location, int id,String name) {
        this.location = location;
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

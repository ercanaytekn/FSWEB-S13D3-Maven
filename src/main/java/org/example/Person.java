package org.example;

public class Person {
    private  String firstName;
    private String lastName;
    private int age;
    private String adress;
    private int weight;
    private double height;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public Person(String firstName, String lastName, int age, String adress, int weight, double height) {
        this(firstName, lastName, age);
        this.adress = adress;
        this.weight = weight;
        this.height = height;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getAdress() {
        return adress;
    }

    public boolean isTeen() {
        return age >= 13 && age <= 19;
    }

}

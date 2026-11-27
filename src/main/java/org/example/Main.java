package org.example;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("John", "Doe", 20);
        System.out.println("Firstname: " + person.getFirstName());
        System.out.println("LastName: " + person.getLastName());
        System.out.println("Age: " + person.getAge());

        Person person2 = new Person("Ercan", "Aytekin", 25, "İzmir", 70, 1.78);
        System.out.println("Firstname: " + person2.getFirstName());
        System.out.println("Adress: " + person2.getAdress());
        System.out.println("Teen mi: " + person2.isTeen());
        System.out.println("John teen mi: " + person.isTeen());

        Wall wall = new Wall(5, 4);
        System.out.println("area= " + wall.getArea());
        wall.setHeight(-1.5);
        System.out.println("width= " + wall.getWidth());
        System.out.println("height= " + wall.getHeight());
        System.out.println("area= " + wall.getArea());

    }
}

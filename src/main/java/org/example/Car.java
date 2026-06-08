package org.example;

public class Car {

    public String color;
    public String engine;
    public int doors;

    public Car(String color, String engine, int doors) {
        this.color = color;
        this.engine = engine;
        this.doors = doors;
    }


    public static void changeDoors(Car car, int doors) {
        car.doors = doors;
    }

    public static void changeColor(Car car1, Car car2) {
        Car car3 = new Car("blue", "v5", 4);
        car3.color = car1.color;
        car1.color = car2.color;
        car2.color = car3.color;
    }

    public static void main(String[] args) {
        Car car1 = new Car("red", "v100", 5);
        Car car2 = new Car("green", "v100", 10);
        System.out.println(car1.doors);
        changeDoors(car1,100);
        System.out.println(car1.doors);
        System.out.println(car1.color);
        System.out.println(car2.color);
        changeColor(car1,car2);
        System.out.println(car1.color);
        System.out.println(car2.color);
        System.out.println(1);
    }
}

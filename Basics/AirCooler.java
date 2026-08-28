package Basics;
import java.util.Scanner;
public class AirCooler {
    String model;
    double capacity;
    double temperature;

    public AirCooler(String model, double capacity) {
        this.model = model;
        this.capacity = capacity;
    }

    public void start(double cTemp) {
        this.temperature = cTemp;
    }

    public void incTemp(double amt) {
        this.temperature += amt;
    }

    public void decTemp(double amt) {
        this.temperature -= amt;
    }

    public void display() {
        System.out.println("Model:" + model);
       // System.out.println("Capacity:" + capacity);
        System.out.println("Temperature:" + temperature);
        System.out.println("Capacity:" + capacity);
    }
}




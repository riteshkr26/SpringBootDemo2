package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.beans.ConstructorProperties;
@Component
public class Alien {
    @Value("21")
  private  int age;
 // private Laptop lap1;
  private int salary;
//  @Autowired
 // @Qualifier("com2")
    private Computer com;

    public Alien(){
        System.out.println("Alien Object Created");
    }

    /*public Alien(int age){
        System.out.println(" Param Object Created");
        this.age = age;
    }*/


//    @ConstructorProperties({"lap1","salary", "age"})
//    public Alien(Laptop lap1,int salary,int age){
//        System.out.println(" Param Object Created");  //Constructor Injection
//        this.lap1 = lap1;
//        this.salary = salary;
//        this.age = age;
//    }


    public int getAge() {
        return age;
    }
    // Setter method (Spring yahi call karega Setter Injection ke liye)

    public void setAge(int age) {    // Setter Injection
        System.out.println("Setter called");
        this.age = age;
    }

//    public int getSalary() {
//        return salary;
//    }
//
//    public void setSalary(int salary) {
//        this.salary = salary;
//    }

    public Computer getCom() {
        return com;
    }


    @Autowired
    @Qualifier("laptop")
    public void setCom(Computer com) {
        this.com = com;
    }

//    public Laptop getLap1() {
//        return lap1;
//    }
//
//    public void setLap1(Laptop lap1) {
//        this.lap1 = lap1;
//    }

    public void code(){
        System.out.println("Coding");

    }
}

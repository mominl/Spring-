package org.Murtuza;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component

public class Dev{
//   @Autowired
//   Laptop laptop;


    /// / Constructor dependancy if we not used the autowired
//    Laptop laptop;
//    public Dev(Laptop laptop){
//        this.laptop = laptop;
//    }

    private int age;
    private Laptop laptop;

//    public void getAge(){
//        return age;
//    }


//    public Dev(int age) {
//        this.age = age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public int getAge() {
//        return age;
//    }


    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void build() {
//        laptop.compile();
        System.out.println("working on dependancy injection");

    }
}




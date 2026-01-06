package com.example.studentrecordapp;

public class Student {
    int id;
    String name, father, dob, roll;

    public Student(int id, String name, String father, String dob, String roll) {
        this.id = id;
        this.name = name;
        this.father = father;
        this.dob = dob;
        this.roll = roll;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getFather() { return father; }
    public String getDob() { return dob; }
    public String getRoll() { return roll; }
}

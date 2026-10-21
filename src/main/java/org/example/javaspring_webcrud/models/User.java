package org.example.javaspring_webcrud.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //bazayum stexcum a table
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //primary key, pakagci mejiny auto increment

    private int id;
    private String name;
    private String surname;
    private int age;
    private String img;

    public User(int id, String name, String surname, int age, String img) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.img = img;
    }

    public User(String name, String surname, int age, String img) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.img = img;
    }

    public User() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                '}';
    }
}


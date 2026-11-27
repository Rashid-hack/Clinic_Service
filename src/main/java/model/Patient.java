package model;

public class Patient implements Comparable<Patient> {

    private final int id;
    private String name;
    private int age;
    private boolean urgent;

    public Patient(int id, String name, int age, boolean urgent){
        this.id = id;
        this.name = name;
        this.age = age;
        this.urgent = urgent;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public boolean isUrgent(){
        return urgent;
    }

    @Override
    public int compareTo(Patient other){
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Id: " + id + ", Ad: " + name + ", Yas: " + age + ", Tecili: " + urgent;
    }
}

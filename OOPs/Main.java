package OOPs;
class Student {
    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    void printDetails(){
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Anu", 21);
        s1.printDetails();
    }
}


package serialization;

import java.io.*;

public class SerializeDemo {
    public static void main(String[] args) {
        Student s = new Student(1, "Amit", 85.6);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            out.writeObject(s);
            System.out.println("Student serialized successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package serialization;

import java.io.*;

public class DeserializeDemo {
    public static void main(String[] args) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student s = (Student) in.readObject();
            System.out.println("Deserialized Student: " + s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

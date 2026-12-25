import java.io.*;

class A {
    public static void main(String[] args) throws IOException {
        Student st = new Student("om", 9, new Address("Jabalpur", "MP"));

        new ObjectOutputStream(new FileOutputStream("jay.txt")).writeObject(st);        
    }
}

import java.io.*;

class B {
    public static void main(String[] args) throws IOException, ClassNotFoundException  {
        Student s = (Student)(new ObjectInputStream(new FileInputStream(new File("jay.txt"))).readObject());
        
        System.out.println(s.name);
        System.out.println(s.age);
        System.out.println(s.address.city);
        System.out.println(s.address.state);
    }
}

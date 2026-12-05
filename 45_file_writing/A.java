import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class A {
    public static void main(String[] args) throws IOException {
        File file = new File("jay.txt");
        FileWriter fw = new FileWriter(file);   //FileWriter constructor creates a file if one does not exist...
    }
}

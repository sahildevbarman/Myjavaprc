import java.io.FileWriter;
import java.io.IOException;

class C {
    public static void main(String[] args) {        
        try {
            FileWriter fw = new FileWriter("ghatotkachha.txt");   //FileWriter constructor creates a file if one does not exist...
            fw.write('A');
            fw.write('B');
            fw.write('C');

            fw.flush();

            fw.write(97);
            fw.write(98);
            fw.write(99);

            // fw.flush();

            fw.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
        
        
    }
}

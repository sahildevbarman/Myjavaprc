import java.io.FileWriter;
import java.io.IOException;

class D {
    public static void main(String[] args) {        
        try {
            FileWriter fw = new FileWriter("barbareek.txt");   //FileWriter constructor creates a file if one does not exist...
            
            char[] x = {'1', '^', 'A', 'c', '_', '\n', 'U', 'q'};
            fw.write(x); 

            fw.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}

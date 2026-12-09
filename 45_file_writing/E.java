import java.io.FileWriter;
import java.io.IOException;

class E {
    public static void main(String[] args) {        
        try {
            FileWriter fw = new FileWriter("raju.txt");   //FileWriter constructor creates a file if one does not exist...
            
            
            fw.write("mohan"); 
            fw.write("is"); 
            fw.write("a"); 
            fw.write("good"); 
            fw.write("boy"); 

            fw.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}

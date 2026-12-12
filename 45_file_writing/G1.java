import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

class G1 {
    public static void main(String[] args) {
        File file = new File("abc.txt");

        try {
            FileWriter fw = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("i am learning Go lang");
            bw.newLine();
            bw.write("very easy to understand");
            bw.newLine();
            bw.write("i recommend you to learn the language");

            bw.close();
        } catch(IOException e) {
            e.printStackTrace();
        }        
    }
}

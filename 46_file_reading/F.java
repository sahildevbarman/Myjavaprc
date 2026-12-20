import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;

class F {
    public static void main(String[] args) throws IOException  {
        BufferedReader bfr = new BufferedReader(new FileReader("raju.txt"));

        String str = null;
        while((str = bfr.readLine()) != null)
            System.out.println(str);
        

        bfr.close();
    }    
}

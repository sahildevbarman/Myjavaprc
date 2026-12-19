import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;

class E {
    public static void main(String[] args) throws IOException  {
        BufferedReader bfr = new BufferedReader(new FileReader("raju.txt"));

        System.out.println(bfr.readLine());
        System.out.println(bfr.readLine());
        System.out.println(bfr.readLine());
        System.out.println(bfr.readLine());
        System.out.println(bfr.readLine());

        bfr.close();
    }    
}

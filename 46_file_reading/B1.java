import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

class B1 {
    public static void main(String[] args) throws FileNotFoundException {
        FileReader reader = new FileReader("raju.txt");  // make sure file must be there at current location with some text

        try {
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());
            System.out.println((char)reader.read());

            reader.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}

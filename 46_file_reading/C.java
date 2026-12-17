import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

class C {
    public static void main(String[] args) throws FileNotFoundException {
        FileReader reader = new FileReader("raju.txt"); // make sure file must be there at current location with some
                                                        // text

        try {
            int ch = 0;
            while ((ch = reader.read()) != -1)
                System.out.print((char) ch);

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

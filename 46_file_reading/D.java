import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

class D {
    public static void main(String[] args) throws FileNotFoundException {
        FileReader reader = new FileReader("raju.txt");  // make sure file must be there at current location with some text

        try {
            int count = 0;
            char[] arr = new char[25];
            while((count = reader.read(arr)) != -1) 
                for(char ch : arr)
                    System.out.print(ch);

            

            reader.close();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}

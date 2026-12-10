import java.io.FileWriter;
import java.io.IOException;

class F {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("arjun.txt"); // FileWriter constructor creates a file if one does not
                                                         // exist...

            char[] x = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L' };
            fw.write(x, 3, 4);

            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

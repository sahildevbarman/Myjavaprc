
// import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class B {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("ghatotkachha.txt"); // FileWriter constructor creates a file if one does not
                                                                // exist...
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}

import java.io.File;

class Q {
    public static void main(String[] args) {
        File file = new File("xyz/abc/a");

        System.out.println(file.getParent());
    }
}

import java.io.File;

class P {
    public static void main(String[] args) {
        File file = new File("abc");

        System.out.println(file.exists());
        System.out.println(file.delete());
    }
}

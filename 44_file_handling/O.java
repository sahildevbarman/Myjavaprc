import java.io.File;

class O {
    public static void main(String[] args) {
        File file = new File("abc");

        String[] arr = file.list();

        for(String str : arr) {
            System.out.println(str);
        }
    }    
}
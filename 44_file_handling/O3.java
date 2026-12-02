import java.io.File;

class O3 {
    public static void main(String[] args) {
        File file = new File("abc");

        String[] arr = file.list();

        for(String str : arr) {
            File f = new File(file, str);
            System.out.println(f + " : " + f.getAbsolutePath());
        }
    }    
}

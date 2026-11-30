import java.io.File;

class O1 {
    public static void main(String[] args) {
        File file = new File("abc");

        String[] arr = file.list();

        for (String str : arr) {
            File f = new File(file, str);
            System.out.println(str + " : (" + (f.isDirectory() ? "Folder)" : "File)"));
        }
    }
}

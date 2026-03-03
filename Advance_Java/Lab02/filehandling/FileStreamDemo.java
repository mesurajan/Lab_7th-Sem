import java.io.*;

public class FileStreamDemo {
    public static void main(String[] args) throws Exception {

        FileOutputStream fout = new FileOutputStream("demo.txt");
        String text = "Java is Object oriented programming";
        fout.write(text.getBytes());
        fout.close();

        FileInputStream fin = new FileInputStream("demo.txt");

        int i;
        int vowels = 0;

        while ((i = fin.read()) != -1) {
            char ch = (char) i;
            if ("aeiouAEIOU".indexOf(ch) != -1) {
                vowels++;
            }
        }

        fin.close();

        System.out.println("Total vowels: " + vowels);
    }
}
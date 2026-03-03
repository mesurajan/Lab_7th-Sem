import java.io.*;

public class FileWriterReaderDemo {
    public static void main(String[] args) throws Exception {

        FileWriter fw = new FileWriter("data.txt");
        fw.write("Hello Java File Handling");
        fw.close();

        FileReader fr = new FileReader("data.txt");

        int i;
        while ((i = fr.read()) != -1) {
            System.out.print((char) i);
        }

        fr.close();
    }
}
import java.io.*;

public class StudentFile {
    public static void main(String[] args) throws Exception {

        FileWriter fw = new FileWriter("student.txt");
        fw.write("101 Ram Kathmandu 9841234567\n");
        fw.write("102 Sita Kritipur 9800000000\n");
        fw.write("106 Hari Kritipur 9800000000\n");
        fw.close();

        BufferedReader br = new BufferedReader(new FileReader("student.txt"));

        String line;
        while ((line = br.readLine()) != null) {
            if (line.contains("Kritipur")) {
                System.out.println("Student from Kritipur:");
                System.out.println(line);
            }
        }

        br.close();
    }
}
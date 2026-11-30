
import java.io.FileOutputStream;
import java.io.IOException;

public class Filehandling {
    public static void main(String[] args) {

        try {
            FileOutputStream fos = new FileOutputStream("demo.txt", true);

            String message = "Hello Dnyaneshwari, this is FileOutputStream.";

            byte[] data = message.getBytes();

            fos.write(data);

            fos.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}

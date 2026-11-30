   
import java.io.FileOutputStream;
import java.io.IOException;

public class AppendExample {
    public static void main(String[] args) {

        try {
            FileOutputStream fos = new FileOutputStream("demo.txt", true);

            String message = "\n Hello Dnyaneshwari, this is FileOutputStream.";

            fos.write(message.getBytes());

            fos.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}

    


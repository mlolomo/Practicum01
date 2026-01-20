import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.BufferedWriter;
import java.io.IOException;

public class PersonGenerator {
    public static void main(String[] args) {

        // storing persons records
        ArrayList<String> people = new ArrayList<>();

        System.out.println("Person Generator");

        Scanner in = new Scanner(System.in);

        boolean done = false;

        while (!done) {

            String id = SafeInput.getNonZeroLenString(in, "Enter ID");
            String firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter Last Name");
            String title = SafeInput.getNonZeroLenString(in, "Enter Title");
            int yob = SafeInput.getInt(in, "Enter Year of Birth");

            String record = id + ", " + firstName + ", " + lastName + ", " + title + ", " + yob;
            people.add(record);

            done = !SafeInput.getYNConfirm(in, "Do you want to add another person?");
        }

        // Asking for output file name
        String fileName = SafeInput.getNonZeroLenString(in, "Enter output file name");

        Path file = Paths.get(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {

            for (String person : people) {
                writer.write(person);
                writer.newLine();
            }

            System.out.println("The data you entered is successfully written to " + fileName);

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}

import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.BufferedWriter;
import java.io.IOException;

public class ProductWriter {
    public static void main(String[] args) {

        ArrayList<String> products = new ArrayList<>();

        System.out.println("Product Writer");

        Scanner in = new Scanner(System.in);

        boolean done = false;

        while (!done) {

            String id = SafeInput.getNonZeroLenString(in, "Enter Product ID");
            String name = SafeInput.getNonZeroLenString(in, "Enter Product Name");
            String description = SafeInput.getNonZeroLenString(in, "Enter Product Description");
            double cost = SafeInput.getDouble(in, "Enter Product Cost");

            String record = id + ", " + name + ", " + description + ", " + cost;
            products.add(record);

            done = !SafeInput.getYNConfirm(in, "Do you want to add another product?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter output file name");
        Path file = Paths.get(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {

            for (String product : products) {
                writer.write(product);
                writer.newLine();
            }

            System.out.println("Your data is successfully written to " + fileName);

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}

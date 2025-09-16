package Task4;

import java.io.*;

public class ProductsFilter {
    public static void main(String[] args) {
        String inputFile = "products.csv";
        String outputFile = "filtered_products.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             FileWriter fw = new FileWriter(outputFile)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    double price = Double.parseDouble(parts[1].trim());
                    if (price > 1000) {
                        fw.write(line + System.lineSeparator());
                    }
                }
            }
            System.out.println("Filtered products written to " + outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


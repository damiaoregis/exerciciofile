//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Product;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    List<Product> list = new ArrayList<>();

    System.out.print("Enter File path: ");
    String path = sc.nextLine();

    File file = new File(path);
    String sourceFolderStr = file.getParent();

    boolean success = new File(sourceFolderStr + "\\out").mkdir();  

    System.out.println("Directory created successfully: " + success);

    String targetFileStr = sourceFolderStr + "\\out\\summary.csv";


    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
        String line = br.readLine();
        while (line != null) {
            String[] fields = line.split(",");
            String name = fields[0];
            double price = Double.parseDouble(fields[1]);
            int qtd = Integer.parseInt(fields[2]);
            list.add(new Product(name, price, qtd));
            line = br.readLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileStr))) {
            for (Product item : list) {
                bw.write(item.getName() + ", " + String.format("%.2f", item.totalValueInStock()));
                bw.newLine();
            }
            System.out.println("File created: " + targetFileStr);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }


}


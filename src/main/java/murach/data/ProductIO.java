package murach.data;

import java.io.*;
import java.util.*;
import murach.model.cart.Product;

public class ProductIO {

    public static Product getProduct(String productCode) {
        Product p = new Product();
        p.setCode(productCode);
        if (productCode == null) {
            return p;
        }

        if (productCode.equals("8601")) {
            p.setDescription("86 (the band) - True Life Songs and Pictures");
            p.setPrice(14.95);
        } else if (productCode.equals("pf01")) {
            p.setDescription("Paddlefoot - The First CD");
            p.setPrice(12.95);
        } else if (productCode.equals("pf02")) {
            p.setDescription("Paddlefoot - The Second CD");
            p.setPrice(14.95);
        } else if (productCode.equals("jr01")) {
            p.setDescription("Joe Rut - Genuine Wood Grained Finish");
            p.setPrice(14.95);
        }
        return p;
    }

    public static Product getProduct(String code, String filepath) {
        try {
            File file = new File(filepath);
            BufferedReader in = new BufferedReader(new FileReader(file));

            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                String productCode = t.nextToken();
                if (code.equalsIgnoreCase(productCode)) {
                    String description = t.nextToken();
                    double price = Double.parseDouble(t.nextToken());
                    Product p = new Product();
                    p.setCode(code);
                    p.setDescription(description);
                    p.setPrice(price);
                    in.close();
                    return p;
                }
                line = in.readLine();
            }
            in.close();
            return null;
        } catch (IOException e) {
            System.err.println(e);
            return null;
        }
    }

    public static ArrayList<Product> getProducts(String filepath) {
        ArrayList<Product> products = new ArrayList<Product>();
        File file = new File(filepath);
        try {
            BufferedReader in = new BufferedReader(new FileReader(file));

            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                String code = t.nextToken();
                String description = t.nextToken();
                String priceAsString = t.nextToken();
                double price = Double.parseDouble(priceAsString);
                Product p = new Product();
                p.setCode(code);
                p.setDescription(description);
                p.setPrice(price);
                products.add(p);
                line = in.readLine();
            }
            in.close();
            return products;
        } catch (IOException e) {
            System.err.println(e);
            return null;
        }
    }
}

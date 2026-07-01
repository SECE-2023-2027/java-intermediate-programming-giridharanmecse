import java.util.*;
public class Main{
    public static void main(String[] args){
        String productId;
        String productName;
        Double price;
        Integer stockQuantity;
        Product p;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the No of Products");
        int n = Integer.parseInt(sc.nextLine());
        List<Product> pl = new ArrayList<Product>();
        for(int i=0;i<n;i++){
            String [] ip = sc.nextLine().split(",");
            productId = ip[0];
            productName = ip[1];
            price = Double.parseDouble(ip[2]);
            stockQuantity = Integer.parseInt(ip[3]);
            p = new Product(productId,productName,price,stockQuantity);
            pl.add(p);
        }

        for(Product p1:pl){
            p1.applyDiscount(10.0);
            System.out.println(p1);
        }



    }
}
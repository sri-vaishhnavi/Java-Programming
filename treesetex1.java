import java.util.*;
public class treesetex1 {
    public static void main(String[] args) {
        TreeSet<Double> prices = new TreeSet<>();

        prices.add(500.0);
        prices.add(150.0);
        prices.add(750.0);
        prices.add(200.0);
        prices.add(1000.0);
        prices.add(350.0);


        System.out.println("Product Prices in Ascending Order:");
        System.out.println(prices);

        
        System.out.println("Product Prices in Descending Order:");
        System.out.println(prices.descendingSet());

        
        System.out.println("Smallest Price: " + prices.first());

        System.out.println("Largest Price: " + prices.last());
    }
}

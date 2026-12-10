import java.util.*;

class Cashier {
    private int n, discount, count;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (double) priceMap.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            total *= (100.0 - discount) / 100.0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
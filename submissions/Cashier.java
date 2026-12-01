// Question: https://leetcode.com/problems/apply-discount-every-n-orders/description/

class Cashier {
    private double ratioAfterDiscount;
    private int[] pricesToProductMap;
    private int countCustomers;
    private int n;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        countCustomers = 0;
        pricesToProductMap = new int[201];
        ratioAfterDiscount = (100.0 - (double) discount) / 100.0;
        this.n = n;

        for (int i = 0; i < products.length; i++) {
            pricesToProductMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double result = 0;

        for (int j = 0; j < product.length; j++) {
            result += pricesToProductMap[product[j]] * amount[j];
        }
        if (++countCustomers % n == 0) {
            result *= ratioAfterDiscount;
        }

        return result;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */

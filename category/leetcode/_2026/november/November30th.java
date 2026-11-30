package category.leetcode._2026.november;

public class November30th {

    private static class Cashier {

        private final int[] priceById = new int[201];
        private final int n;
        private final double discountMultiplier;
        private int orderCount;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discountMultiplier = (100 - discount) / 100.0;

            for (int i = 0; i < products.length; i++) {
                priceById[products[i]] = prices[i];
            }
        }

        public double getBill(int[] product, int[] amount) {
            int total = 0;

            for (int i = 0; i < product.length; i++) {
                total += priceById[product[i]] * amount[i];
            }

            orderCount++;

            return orderCount % n == 0 ? total * discountMultiplier : total;
        }
    }
}

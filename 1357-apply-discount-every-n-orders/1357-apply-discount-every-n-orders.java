class Cashier {
    int n, discount, count;
    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;
        count++;

        for (int i = 0; i < product.length; i++) {
            total += map.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            total = total - (total * discount / 100);
        }

        return total;
    }
}
class Cashier {
    int n , discount;
    int[] products , prices;
    int k;
    Map<Integer,Integer> productId;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n ;
        this.k = 0;
        this.productId = new HashMap<>();
        this.discount = discount;
        this.products = Arrays.copyOf(products,products.length);
        this.prices = Arrays.copyOf(prices,products.length);
        for(int i = 0 ; i < products.length ; ++i){
            productId.put(products[i],i);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        this.k++;
        double bill = 0;
        for(int i = 0 ; i < product.length ; ++i){
            bill += 1.0 * amount[i] * this.prices[productId.get(product[i])];
        }
        double finalBill = bill;
        if(k % n == 0)
            finalBill = bill * (1.0*(100 - this.discount)/100);
        return finalBill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
class Cashier {
        
        int  dis;
        int coust=1;
        int n;
        
        Map<Integer,Integer> price;
    public Cashier(int n, int discount, int[] products, int[] prices) {
            price=new HashMap<>();
            this.n=n;
            dis=discount;

            for(int i=0;i<products.length;i++){
                price.put(products[i],prices[i]);
            }
    }
    
    public double getBill(int[] product, int[] amount) {
        double tot=0.0;
        for(int i=0;i<product.length;i++){
            tot+=price.get(product[i])*amount[i];
        }

        if(coust%n==0){
            double bill=tot*((double)(100-dis)/100);

            tot=bill;
        }
        coust++;

        return tot;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
class Product{
        private String name;
        private double price;
        static int count = 0;

        public Product(String name, double price){
            this.name = name;
            this.price = price;
            count++;
        }

        void show(){
            System.out.println("Product name: "+this.name+" Price: "+this.price);
        }
}

public class staticV{
    public static void main(String[] args) {
        Product p1 = new Product("A", 10);
        Product p2 = new Product("B", 20);
        Product p3 = new Product("C", 5);

        p1.show();
        p2.show();
        p3.show();

        System.out.println(Product.count);

    }
}
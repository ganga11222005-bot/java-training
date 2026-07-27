class product {
    private int productid;
    private String productname;
    private double productprice;
    public void setProductId(int productid) {
        this.productid = productid;
    }
    public int getProductId() {
        return productid;
    }
    public void setProductName(String productname) {
        this.productname = productname;
    }
    public String getProductName() {
        return productname;
    }
    public void setProductPrice(double productprice) {
        this.productprice = productprice;
    }
    public double getProductPrice() {
        return productprice;
    }
}
public class MainProduct {
    public static void main(String[] args) {
        product pro = new product();
        pro.setProductId(101);
        pro.setProductName("Laptop");
        pro.setProductPrice(75000.00);

        System.out.println("Product ID: " + pro.getProductId());
        System.out.println("Product Name: " + pro.getProductName());
        System.out.println("Product Price: " + pro.getProductPrice());
    }
}   
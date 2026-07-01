public class Product{
    private String producrId;
    private String productName;
    private Double price;
    private Integer stockQuantity;

    public Product(String producrId, String productName, Double price, Integer stockQuantity) {
        this.producrId = producrId;
        this.productName = productName;
        setPrice(price);
        setStockQuantity(stockQuantity);
    }

    public String getProducrId() {
        return producrId;
    }

    public void setProducrId(String producrId) {
        this.producrId = producrId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {

        if(price<0.0){
            this.price = 0.0;
        } else {
            this.price = price;
        }


    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {

        if(stockQuantity <0){
            this.stockQuantity = 0;
        } else {
            this.stockQuantity = stockQuantity;
        }

    }

    public void applyDiscount(Double persentage){
        setPrice(price - (price *(persentage/100)));
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Product{" +
                "producrId='" + producrId + '\'' +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                '}';
    }
}
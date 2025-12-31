package pl.edu.vistula.firstrestapi.product.api.request;

public class UpdateProductRequest {
    private String name;
    private Double price;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}

package Lab2.bai2;

public class SanPham {

    private String id;
    private String name;
    private double price;
    private LoaiSanPham category;

    public SanPham(String id, String name, double price, LoaiSanPham category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LoaiSanPham getCategory() {
        return category;
    }

    public void setCategory(LoaiSanPham category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + price + " - " + category;
    }
}
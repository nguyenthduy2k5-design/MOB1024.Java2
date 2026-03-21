package Lab1;

public class SanPham {

    private String id;
    private String name;
    private double basePrice;

    public SanPham(String id, String name, double basePrice) {

        if(id == null || id.isEmpty()){
            System.out.println("id khong hop le");
        }

        if(basePrice < 0){
            basePrice = 0;
        }

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public double getBasePrice(){
        return basePrice;
    }

    public double finalPrice(){
        return basePrice;
    }

    @Override
    public String toString(){
        return id + " - " + name + " - " + basePrice;
    }

}
package Lab1;

public class SanPhamNhapKhau extends SanPham {

    private double importTaxRate;
    private double shippingFee;

    public SanPhamNhapKhau(String id, String name, double basePrice,
                           double importTaxRate, double shippingFee) {

        super(id, name, basePrice);

        if(importTaxRate < 0 || importTaxRate > 1){
            importTaxRate = 0;
        }

        if(shippingFee < 0){
            shippingFee = 0;
        }

        this.importTaxRate = importTaxRate;
        this.shippingFee = shippingFee;
    }

    @Override
    public double finalPrice(){

        return getBasePrice()
                + getBasePrice()*importTaxRate
                + shippingFee;

    }

}
package Lab1;

public class NhanVien {

    private String id;
    private String name;
    private double basicSalary;

    public NhanVien(String id, String name, double basicSalary){

        if(id == null || id.isEmpty()){
            System.out.println("ID khong duoc rong");
        }else{
            this.id = id;
        }

        this.name = name;

        if(basicSalary >= 0){
            this.basicSalary = basicSalary;
        }
    }

    public double income(){
        return basicSalary;
    }

    public double getBasicSalary(){
        return basicSalary;
    }

    @Override
    public String toString(){
        return "ID: " + id +
               ", Name: " + name +
               ", Basic Salary: " + basicSalary;
    }
}
package Lab1;

public class NhanVienFullTime extends NhanVien {

    private double bonus;
    private double penalty;

    public NhanVienFullTime(String id, String name, double basicSalary,
                            double bonus, double penalty){

        super(id, name, basicSalary);

        if(bonus >= 0){
            this.bonus = bonus;
        }

        if(penalty >= 0){
            this.penalty = penalty;
        }
    }

    @Override
    public double income(){
        return getBasicSalary() + bonus - penalty;
    }

    @Override
    public String toString(){
        return super.toString() +
               ", Bonus: " + bonus +
               ", Penalty: " + penalty;
    }
}
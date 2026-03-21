package Lab1;

public class NhanVienPartTime extends NhanVien {

    private double workingHours;
    private double hourlyRate;

    public NhanVienPartTime(String id, String name,
                            double workingHours,
                            double hourlyRate) {

        super(id, name, 0);

        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double income(){

        return workingHours * hourlyRate;

    }

}	
package Lab2.Bai3;

import java.util.ArrayList;
import java.util.List;

public class DichVuNhanVien {

    List<NhanVien> ds = new ArrayList<>();

    public void them(NhanVien nv){
        ds.add(nv);
    }

    public void hienThi(){
        for(NhanVien nv : ds){
            System.out.println(nv);
        }
    }

    public NhanVien tim(String id){
        for(NhanVien nv : ds){
            if(nv.getId().equalsIgnoreCase(id)){
                return nv;
            }
        }
        return null;
    }

    public void capNhatLuong(String id,double salary){
        NhanVien nv = tim(id);
        if(nv != null){
            nv.setSalary(salary);
        }
    }
}
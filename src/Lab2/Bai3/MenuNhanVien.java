package Lab2.Bai3;

import java.util.Scanner;

public class MenuNhanVien {

    static Scanner sc=new Scanner(System.in);
    static DichVuNhanVien dv=new DichVuNhanVien();

    public static void menu(){

        int chon;

        do{

            System.out.println("\n===== QUAN LY NHAN VIEN =====");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim nhan vien");
            System.out.println("4. Cap nhat luong");
            System.out.println("0. Quay lai");

            System.out.print("Chon: ");
            chon=Integer.parseInt(sc.nextLine());

            switch(chon){

                case 1: them();break;
                case 2: dv.hienThi();break;
                case 3: tim();break;
                case 4: capNhat();break;
            }

        }while(chon!=0);
    }

    static void them(){

        System.out.print("ID: ");
        String id=sc.nextLine();

        System.out.print("Name: ");
        String name=sc.nextLine();

        double salary = nhapDouble("Salary: ");

        dv.them(new NhanVien(id,name,salary));
    }

    static void tim(){

        System.out.print("Nhap ID: ");
        String id=sc.nextLine();

        NhanVien nv=dv.tim(id);

        if(nv==null)
            System.out.println("Khong tim thay");
        else
            System.out.println(nv);
    }

    static void capNhat(){

        System.out.print("Nhap ID: ");
        String id=sc.nextLine();

        System.out.print("Luong moi: ");
        double salary=Double.parseDouble(sc.nextLine());

        dv.capNhatLuong(id,salary);
    }
    static int nhapInt(String msg){
        while(true){
            try{
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            }catch(Exception e){
                System.out.println("Nhap so hop le!");
            }
        }
    }

    static double nhapDouble(String msg){
        while(true){
            try{
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            }catch(Exception e){
                System.out.println("Nhap so hop le!");
            }
        }
    }
}
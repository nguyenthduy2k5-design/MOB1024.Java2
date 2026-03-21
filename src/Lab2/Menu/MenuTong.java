package Lab2.Menu;

import java.util.Scanner;
import Lab2.Bai1.MenuSinhVien;
import Lab2.bai2.MenuSanPham;
import Lab2.Bai3.MenuNhanVien;

public class MenuTong {

    static Scanner sc = new Scanner(System.in);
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

    public static void xoaManHinh(){
        for(int i=0;i<30;i++){
            System.out.println();
        }
    }

    public static void tamDung(){
        System.out.println("\nNhan Enter de tiep tuc...");
        sc.nextLine();
    }

    public static void main(String[] args) {

        int chon;

        do{

            xoaManHinh();

            System.out.println("==================================");
            System.out.println("              LAB 2               ");
            System.out.println("==================================");
            System.out.println("1. Quan ly Sinh Vien");
            System.out.println("2. Quan ly San Pham");
            System.out.println("3. Quan ly Nhan Vien");
            System.out.println("0. Thoat");
            System.out.println("==================================");

            try{

            	chon = nhapInt("Chon: ");

                switch(chon){

                    case 1:
                        MenuSinhVien.menu();
                        break;

                    case 2:
                        MenuSanPham.menu();
                        break;

                    case 3:
                        MenuNhanVien.menu();
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh");
                        break;

                    default:
                        System.out.println("Chon sai!");
                        tamDung();
                }

            }catch(Exception e){
                System.out.println("Nhap so hop le!");
                tamDung();
                chon=-1;
            }

        }while(chon!=0);
    }
}
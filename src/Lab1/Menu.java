package Lab1;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<SanPham> dsSanPham = new ArrayList<>();
    static ArrayList<NhanVien> dsNhanVien = new ArrayList<>();

    public static void main(String[] args) {

        int chon;

        do {

            xoaManHinh();

            System.out.println("========= MENU =========");
            System.out.println("1. Tao du lieu mau");
            System.out.println("2. Hien thi san pham");
            System.out.println("3. San pham gia cao nhat");
            System.out.println("4. Hien thi nhan vien");
            System.out.println("5. Nhan vien thu nhap cao nhat");
            System.out.println("0. Thoat");
            System.out.println("========================");

            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {

                case 1:
                    taoDuLieu();
                    tamDung();
                    break;

                case 2:
                    hienThiSanPham();
                    tamDung();
                    break;

                case 3:
                    sanPhamGiaMax();
                    tamDung();
                    break;

                case 4:
                    hienThiNhanVien();
                    tamDung();
                    break;

                case 5:
                    nhanVienLuongMax();
                    tamDung();
                    break;

            }

        } while (chon != 0);

    }

    public static void taoDuLieu() {

        dsSanPham.clear();
        dsNhanVien.clear();

        dsSanPham.add(new SanPham("P1", "But", 10));
        dsSanPham.add(new SanPham("P2", "Vo", 5));
        dsSanPham.add(new SanPhamNhapKhau("P3", "Laptop", 1000, 0.1, 50));
        dsSanPham.add(new SanPhamNhapKhau("P4", "Phone", 800, 0.15, 40));
        dsSanPham.add(new SanPham("P5", "Thuoc", 20));

        dsNhanVien.add(new NhanVienFullTime("E1", "An", 500, 100, 20));
        dsNhanVien.add(new NhanVienFullTime("E2", "Binh", 600, 120, 30));
        dsNhanVien.add(new NhanVienPartTime("E3", "Cuong", 50, 5));
        dsNhanVien.add(new NhanVienPartTime("E4", "Dung", 40, 6));
        dsNhanVien.add(new NhanVien("E5", "Hoa", 400));

        System.out.println("Da tao du lieu mau");
    }

    public static void hienThiSanPham() {

        for (SanPham sp : dsSanPham) {
            System.out.println(sp + " | finalPrice = " + sp.finalPrice());
        }

    }

    public static void sanPhamGiaMax() {

        SanPham max = dsSanPham.get(0);

        for (SanPham sp : dsSanPham) {
            if (sp.finalPrice() > max.finalPrice()) {
                max = sp;
            }
        }

        System.out.println("San pham gia cao nhat:");
        System.out.println(max + " | finalPrice = " + max.finalPrice());
    }

    public static void hienThiNhanVien() {
    	for (NhanVien nv : dsNhanVien) {
            System.out.println(nv + " | income = " + nv.income());
        }

    }

    public static void nhanVienLuongMax() {

        NhanVien max = dsNhanVien.get(0);

        for (NhanVien nv : dsNhanVien) {
            if (nv.income() > max.income()) {
                max = nv;
            }
        }

        System.out.println("Nhan vien thu nhap cao nhat:");
        System.out.println(max + " | income = " + max.income());
    }

    public static void tamDung() {

        System.out.println("\nNhan Enter de tiep tuc...");
        sc.nextLine();

    }

    public static void xoaManHinh() {

        for (int i = 0; i < 40; i++) {
            System.out.println();
        }

    }

}
    
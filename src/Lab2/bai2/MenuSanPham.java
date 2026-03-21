package Lab2.bai2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MenuSanPham {

    static Scanner sc = new Scanner(System.in);
    static List<SanPham> ds = new ArrayList<>();

    public static void menu() {

        int chon;

        do {

            System.out.println("\n===== QUAN LY SAN PHAM =====");
            System.out.println("1. Them san pham");
            System.out.println("2. Hien thi danh sach san pham");
            System.out.println("3. Thong ke san pham theo loai");
            System.out.println("4. Tong gia tri san pham theo loai");
            System.out.println("0. Quay lai");

            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {

                case 1:
                    them();
                    break;

                case 2:
                    hienThi();
                    break;

                case 3:
                    thongKeSoLuong();
                    break;

                case 4:
                    thongKeGiaTri();
                    break;

            }

        } while (chon != 0);
    }

    static void them() {

        System.out.print("Nhap ID: ");
        String id = sc.nextLine();

        System.out.print("Nhap Name: ");
        String name = sc.nextLine();

        System.out.print("Nhap Price: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.println("Chon loai san pham:");
        System.out.println("1. FOOD");
        System.out.println("2. ELECTRONIC");
        System.out.println("3. CLOTHING");

        int loai = Integer.parseInt(sc.nextLine());

        LoaiSanPham category = LoaiSanPham.FOOD;

        switch (loai) {
            case 1:
                category = LoaiSanPham.FOOD;
                break;
            case 2:
                category = LoaiSanPham.ELECTRONIC;
                break;
            case 3:
                category = LoaiSanPham.CLOTHING;
                break;
        }

        ds.add(new SanPham(id, name, price, category));
    }

    static void hienThi() {

        for (SanPham sp : ds) {
            System.out.println(sp);
        }

    }

    static void thongKeSoLuong() {

        Map<LoaiSanPham, Integer> dem = new HashMap<>();

        for (SanPham sp : ds) {

            LoaiSanPham loai = sp.getCategory();

            dem.put(loai, dem.getOrDefault(loai, 0) + 1);
        }

        for (Map.Entry<LoaiSanPham, Integer> e : dem.entrySet()) {

            System.out.println(e.getKey() + " : " + e.getValue());

        }

    }

    static void thongKeGiaTri() {

        Map<LoaiSanPham, Double> tong = new HashMap<>();

        for (SanPham sp : ds) {

            LoaiSanPham loai = sp.getCategory();

            tong.put(loai, tong.getOrDefault(loai, 0.0) + sp.getPrice());
        }

        for (Map.Entry<LoaiSanPham, Double> e : tong.entrySet()) {
        	System.out.println(e.getKey() + " : " + e.getValue());

        }

    }
}
        
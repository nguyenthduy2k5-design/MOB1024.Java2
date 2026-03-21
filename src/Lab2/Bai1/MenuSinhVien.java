package Lab2.Bai1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuSinhVien {

    static Scanner sc = new Scanner(System.in);
    static List<SinhVien> ds = new ArrayList<>();

    public static void menu() {

        int chon;

        do {

            System.out.println("\n===== QUAN LY SINH VIEN =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Hien thi sinh vien theo loai");
            System.out.println("4. Dem so luong sinh vien theo loai");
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
                    hienThiTheoLoai();
                    break;

                case 4:
                    thongKe();
                    break;

            }

        } while (chon != 0);
    }

    static void them() {

        System.out.print("Nhap ID: ");
        String id = sc.nextLine();

        System.out.print("Nhap Name: ");
        String name = sc.nextLine();

        System.out.println("Chon loai sinh vien:");
        System.out.println("1. REGULAR");
        System.out.println("2. PART_TIME");
        System.out.println("3. INTERNATIONAL");

        int loai = Integer.parseInt(sc.nextLine());

        LoaiSinhVien type = LoaiSinhVien.REGULAR;

        switch (loai) {
            case 1:
                type = LoaiSinhVien.REGULAR;
                break;
            case 2:
                type = LoaiSinhVien.PART_TIME;
                break;
            case 3:
                type = LoaiSinhVien.INTERNATIONAL;
                break;
        }

        ds.add(new SinhVien(id, name, type));
    }

    static void hienThi() {

        for (SinhVien sv : ds) {
            System.out.println(sv);
        }

    }

    static void hienThiTheoLoai() {

        System.out.println("1. REGULAR");
        System.out.println("2. PART_TIME");
        System.out.println("3. INTERNATIONAL");

        int loai = Integer.parseInt(sc.nextLine());

        LoaiSinhVien type = LoaiSinhVien.REGULAR;

        switch (loai) {
            case 1:
                type = LoaiSinhVien.REGULAR;
                break;
            case 2:
                type = LoaiSinhVien.PART_TIME;
                break;
            case 3:
                type = LoaiSinhVien.INTERNATIONAL;
                break;
        }

        for (SinhVien sv : ds) {

            if (sv.getType() == type) {
                System.out.println(sv);
            }

        }

    }

    static void thongKe() {

        int regular = 0;
        int part = 0;
        int inter = 0;

        for (SinhVien sv : ds) {
        	switch (sv.getType()) {

            case REGULAR:
                regular++;
                break;

            case PART_TIME:
                part++;
                break;

            case INTERNATIONAL:
                inter++;
                break;
        }
    }

    System.out.println("REGULAR: " + regular);
    System.out.println("PART_TIME: " + part);
    System.out.println("INTERNATIONAL: " + inter);

}

}
        
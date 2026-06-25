package com.mycompany.tugaspbo2;

public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("Jhon Hartman Benigno Tambun", "2410010197");
        
        Mahasiswa mhs2 = new Mahasiswa("Raihan", "10110026", 4, 3.8);

        System.out.println("Data Mahasiswa 1:");
        mhs1.tampilkanData();
        System.out.println("Status: " + mhs1.cekStatusKelulusan());

        System.out.println("===============================");

        System.out.println("Data Mahasiswa 2:");
        mhs2.tampilkanData();
        System.out.println("Status: " + mhs2.cekStatusKelulusan());
    }
}



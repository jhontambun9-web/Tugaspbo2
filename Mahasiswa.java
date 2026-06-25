package com.mycompany.tugaspbo2;

public class Mahasiswa {
    String nama;
    String npm;
    int semester;
    double ipk;

    public Mahasiswa(String nama, String npm) {
        this.nama = nama;
        this.npm = npm;
        this.semester = 1;
        this.ipk = 0.0;
    }

    public Mahasiswa(String nama, String npm, int semester, double ipk) {
        this.nama = nama;
        this.npm = npm;
        this.semester = semester;
        this.ipk = ipk;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM: " + npm);
        System.out.println("Semester: " + semester);
        System.out.println("IPK: " + ipk);
    }

    public String cekStatusKelulusan() {
        if (ipk >= 3.5) {
            return "Cumlaude";
        } else if (ipk >= 2.75) {
            return "Sangat Memuaskan";
        } else {
            return "Memuaskan";
        }
    }
}

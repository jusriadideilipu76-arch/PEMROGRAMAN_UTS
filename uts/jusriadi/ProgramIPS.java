/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts.jusriadi;

import java.util.Scanner;

public class ProgramIPS {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah Mata Kuliah: ");
        int jumlah = input.nextInt();
        input.nextLine();

        double totalMutu = 0;
        int totalSks = 0;

        for(int i=1;i<=jumlah;i++){

            Matkul m = new Matkul();

            System.out.println("\nMata Kuliah ke-" + i);

            System.out.print("Nama: ");
            m.nama = input.nextLine();

            System.out.print("SKS: ");
            m.sks = input.nextInt();
            input.nextLine();

            System.out.print("Nilai Huruf: ");
            m.nilai = input.nextLine();

            double mutu = m.bobotNilai() * m.sks;

            totalMutu += mutu;
            totalSks += m.sks;

        }

        double ips = totalMutu / totalSks;

        System.out.println("\nIPS = " + ips);
    }
}

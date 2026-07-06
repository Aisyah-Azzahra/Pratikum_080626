/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum080626;

/**
 *
 * @author ASUS
 */
import java.util.Scanner;

public class ExceptThrow {
    
    static void cekNilai(int nilai) throws Exception{
        if(nilai<0){
           throw new Exception("Nilai Tidak Boelh negatif"); 
        }
        else if(nilai >100){
           throw new Exception("Nilai Maksimum 100"); 
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        try {
        System.out.println("Masukkan sebuah angka = ");
        int angka = input.nextInt();
        cekNilai(angka);
        }
        catch(Exception e){
            System.out.println("gagal : " +e.getMessage());
        }
        finally{
            System.out.println("Sistem Berhasil");
        }
    }
    
}


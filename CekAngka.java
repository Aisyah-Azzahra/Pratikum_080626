/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum080626;

/**
 *
 * @author ASUS
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class CekAngka {
    
    public static void main(String[] args) {
        int a,b;
        Scanner input = new Scanner (System.in);
        try{
            System.out.println ("Masukkan Pembilang = ");
            a = input.nextInt();
            System.out.println ("Masukkan Penyebut = ");
            b = input.nextInt();
            int hasil;
            hasil = a/b;
            System.out.println("Hasil Pembagian = " + hasil);
        }
        catch(InputMismatchException e){
            System.out.println("Harus Input Angka");  
        }
        catch(ArithmeticException e){
            System.out.println("Tidak boleh ada Pembagian dengan 0");   
        }
        finally{
            System.out.println("Pengecekan Angka Sukses");
        }
    }
    
}
    


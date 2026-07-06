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

public class cekArray {
    
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int [] angka ={10, 20, 30, 40, 50};
        try{
           System.out.println("Mau Bagi Angka Index Ke Berapa = ");
           int index = input.nextInt();
           System.out.println("Angka pada indeks " + index + " adalah " + angka[index]);    
           System.out.println("Mau dibagi berapa = ");
           int pembagi = input.nextInt();
           int hasil = angka[index]/ pembagi;
           System.out.println("hasil pembagian = "+hasil);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Indeks Array tidak ada, masukkan 0-4 ");  
        }
        catch(InputMismatchException e){
            System.out.println("Pastikan input berupa angka ");  
        }
        catch(ArithmeticException e){
            System.out.println("Tidak boleh pembagian dengan 0");  
        }
        finally{
            System.out.println("Proses Selesai, Isi Array Adalah : ");  
            System.out.println("Cara 1");
            for(int i=0;i<angka.length;i++)
                System.out.println(" " + angka[i]);
            System.out.println("Cara 2");
            System.out.println("isi array : " + java.util.Arrays.toString(angka));
        }
        
    }
    
}


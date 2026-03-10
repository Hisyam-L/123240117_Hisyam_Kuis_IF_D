/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg123240117_hisyam_kuis;
import java.util.Scanner;
/**
 *
 * @author Praktikum
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] nilaiArray = new int[100];
        Scanner input = new Scanner(System.in);
            System.out.println("Masukan Jumlah Nilai : ");
            int jumlah = input.nextInt();
            input.nextLine();
            System.out.println("Masukan nama mahasiswa : ");
            String namaMahasiswa = input.nextLine();
            for(int i=0;i<jumlah;i++){
                System.out.println("Masukkan nilai ke-" + (i+1) + " : ");
                nilaiArray[i] = input.nextInt();}
             try{
                 MahasiswaReguler nMahas = new MahasiswaReguler();
                 nMahas.inputNilai(nilaiArray, jumlah);
                 nMahas.hitungNilaiAkhir();
                 nMahas.setNilai(nilaiArray);
                 nMahas.getNilai();
                 nMahas.TampilkanData();
                 
                 MahasiswaBeasiswa nJava = new MahasiswaBeasiswa();
                 nJava.inputNilai(nilaiArray, jumlah);
                 nJava.hitungNilaiAkhir();
                 nJava.setNilai(nilaiArray);
                 nJava.getNilai();
                 nJava.TampilkanData();
        }
        catch(Exception e){
                 System.out.println("Menangkap exception : " + e.getMessage());
             } 
        
        
        finally{
            System.out.println("Projek berhasil di run .....");
        }
        
    }
    
    }


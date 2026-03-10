/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240117_hisyam_kuis;

/**
 *
 * @author Praktikum
 */
public class MahasiswaBeasiswa extends Mahasiswa implements Penilaian {
    private int nilai[] = new int[100];
    
    @Override
    public void TampilkanData() {
        String nama = super.namaPemilik;
        System.out.println("Nama mahasiswa adalah : " + nama);
    }

    @Override
    public void inputNilai(int[] nilai, int data) throws InvalidInput{
        for(int i = 0; i < data; i ++){
            if(nilai[i] < 0 || nilai[i] > 100){
                
                throw new InvalidInput("Input nilai tidak valid : "+nilai[i]);
            }
            
            }
            for(int i = 0; i < data; i ++){
            this.nilai[i] = nilai[i];
            this.setNilai(nilai);
            }
        } //lempar kelas exception 
    { 
        
            
}


    @Override
    public void hitungNilaiAkhir() {
        int nilaiAkhir = 0;
        int[] addNilai = this.getNilai();
        for(int i = 0; i < this.getNilai().length; i ++){
            nilaiAkhir += this.nilai[i];
            }
        System.out.println("Nilai akhir adalah : " + nilaiAkhir);
 
    }
    
    public void setNilai(int Nilai[]){
        this.nilai = Nilai;
    }
    
    public int[] getNilai(){
        return this.nilai;
    }
}

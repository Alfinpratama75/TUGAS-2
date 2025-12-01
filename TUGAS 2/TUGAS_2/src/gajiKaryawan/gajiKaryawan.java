package gajiKaryawan;
import java.util.Scanner;

public class gajiKaryawan {
	 public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
	        String golongan = input.next().toUpperCase();
	        System.out.print("Masukkan Jam Lembur: ");
	        int jamLembur = input.nextInt();

	        double gajiPokok = 0;
	        double gajiLembur = 0;
	        double totalGaji = 0;

	        // Menentukan gaji pokok (pakai if semua)
	        if (golongan.equals("A")) {
	            gajiPokok = 5000000;
	        }
	        if (golongan.equals("B")) {
	            gajiPokok = 6500000;
	        }
	        if (golongan.equals("C")) {
	            gajiPokok = 9500000;
	        }

	        // Menentukan gaji lembur
	        if (jamLembur == 1) {
	            gajiLembur = gajiPokok * 0.30;
	        }
	        if (jamLembur == 2) {
	            gajiLembur = gajiPokok * 0.32;
	        }
	        if (jamLembur == 3) {
	            gajiLembur = gajiPokok * 0.34;
	        }
	        if (jamLembur == 4) {
	            gajiLembur = gajiPokok * 0.36;
	        }
	        if (jamLembur >= 5) {
	            gajiLembur = gajiPokok * 0.38;
	        }

	        totalGaji = gajiPokok + gajiLembur;

	        System.out.println("\n=== HASIL PERHITUNGAN GAJI ===");
	        System.out.println("Golongan        : " + golongan);
	        System.out.println("Gaji Pokok      : Rp " + gajiPokok);
	        System.out.println("Gaji Lembur     : Rp " + gajiLembur);
	        System.out.println("Total Penghasilan: Rp " + totalGaji);

	        input.close();
	    }
}
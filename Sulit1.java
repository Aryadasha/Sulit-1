import java.util.Scanner;

public class Sulit1
 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input jumlah siswa
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = scanner.nextInt();

        // Inisialisasi variabel untuk total nilai
        double totalNilai = 0;

        // Loop untuk memasukkan nilai setiap siswa
        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + i + ": ");
            double nilai = scanner.nextDouble();
            totalNilai += nilai;  // Tambahkan nilai ke total
        }

        // Hitung rata-rata
        double rataRata = totalNilai / jumlahSiswa;

        // Tampilkan hasil dengan format 2 desimal
        System.out.printf("Rata-rata nilai ujian adalah: %.2f\n", rataRata);

        scanner.close();
    }
}

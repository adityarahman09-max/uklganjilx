import java.util.Scanner;

public class uklganjil6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Selamat datang di program peminjaman buku Perpustakaan SMK Telkom Malang!");
        System.out.println("Masukkan nama Anda: ");
        String nama = scanner.nextLine();
        System.out.println("Masukkan judul buku yang ingin dipinjam: ");
        String judulBuku = scanner.nextLine();
        System.out.println("Kategori Buku yang dipinjam");
        System.out.println("1. Kategori A (Buku Pelajaran / Referensi ) ");
        System.out.println("2. Kategori B (Novel / Komik) ");
        System.out.println("3. Kategori C (Majalah / Buku Umum) ");
        System.out.println("Masukkan kategori buku (A/B/C) : ");
        char kategori = scanner.next().toUpperCase().charAt(0);
        System.out.println("Berapa lama (dalam hari) Anda ingin meminjam buku ini? ");
        int lamaPinjam = scanner.nextInt();

        int tarif = 0;
        int denda20 = 0;

        switch (kategori) {
            case 'A':
                tarif = 2000;
                break;
            case 'B':
                tarif = 1500;
                break;
            case 'C':
                tarif = 1000;
                break;
            default:
                System.out.println("Kategori tidak valid. Silakan pilih A, B, atau C.");
        }

        int biayaAwal = tarif * lamaPinjam;
        int denda = 0;
        if (lamaPinjam > 7) {
            int keterlambatan = lamaPinjam - 7;
            denda = keterlambatan * 500;
        } if(lamaPinjam>20){
            int keterlambatan20 = lamaPinjam - 20;
            denda20 = keterlambatan20 * 1000;
        }

            int dendatotal = denda + denda20;
        int totalBiaya = biayaAwal + dendatotal;
        
        System.out.println("\n--- Struk Peminjaman Buku ---");
        System.out.println("Nama Peminjam: " + nama);
        System.out.println("Judul Buku: " + judulBuku);
        if (kategori == 'A') {
            System.out.println("Kategori Buku: Kategori A (Buku Pelajaran / Referensi)");
        } else if (kategori == 'B') {
            System.out.println("Kategori Buku: Kategori B (Novel / Komik)");
        } else if (kategori == 'C') {
            System.out.println("Kategori Buku: Kategori C (Majalah / Buku Umum)");
        }
        System.out.println("Lama Peminjaman: " + lamaPinjam + " hari");
        System.out.println("Biaya Peminjaman: Rp " + biayaAwal);
        System.out.println("Denda Keterlambatan: Rp " + dendatotal );
        System.out.println("Total Biaya yang harus dibayar: Rp " + totalBiaya);

        scanner.close();
    }
}
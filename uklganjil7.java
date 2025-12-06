import java.util.ArrayList;
import java.util.Scanner;

public class uklganjil7 {

    // CLASS COOKIE
    static class Cookie {
        private String nama;
        public int hargaProduksi;
        private int hargaJual;
        private int jumlahTerjual;

        public Cookie(String nama, int hargaProduksi, int hargaJual, int jumlahTerjual) {
            this.nama = nama;
            this.hargaProduksi = hargaProduksi;
            this.hargaJual = hargaJual;
            this.jumlahTerjual = jumlahTerjual;
        }

        public String getNama() {
            return nama;
        }

        public int getTotalBiaya() {
            return hargaProduksi * jumlahTerjual;
        }

        public int getTotalPendapatan() {
            return hargaJual * jumlahTerjual;
        }

        public int getLaba() {
            return getTotalPendapatan() - getTotalBiaya();
        }

        public String getStatus() {
            int laba = getLaba();
            if (laba > 0) return "Laba";
            if (laba < 0) return "Rugi";
            return "Impas";
        }
    }

    
    public static String formatRp(int nominal) {
        
        return "Rp" + String.format("%,d", nominal).replace(',', '.');
        
    }

    
    public static ArrayList<Cookie> inputData(Scanner input) {
        ArrayList<Cookie> data = new ArrayList<>();

        System.out.print("Masukkan jumlah jenis cookies: ");
        int jumlah = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData Cookies ke-" + (i + 1));

            System.out.print("Nama Cookies: ");
            String nama = input.nextLine();

            System.out.print("Harga Produksi: ");
            int hProduksi = input.nextInt();

            System.out.print("Harga Jual: ");
            int hJual = input.nextInt();

            System.out.print("Jumlah Terjual: ");
            int terjual = input.nextInt();
            input.nextLine();

            data.add(new Cookie(nama, hProduksi, hJual, terjual));
        }

        return data;
    }

    
    public static int hitungTotalLaba(ArrayList<Cookie> data) {
        int total = 0;
        for (Cookie c : data) {
            total += c.getLaba();
        }
        return total;
    }

    
    public static Cookie cariLabaTertinggi(ArrayList<Cookie> data) {
        if (data.isEmpty()) return null;

        Cookie max = data.get(0);
        for (Cookie c : data) {
            if (c.getLaba() > max.getLaba()) {
                max = c;
            }
        }
        return max;
    }

    public static Cookie cariProduksiTertinggi(ArrayList<Cookie> data) {
        if (data.isEmpty()) return null;

        Cookie max = data.get(0);
        for (Cookie c : data) {
            if (c.getTotalBiaya() > max.getTotalBiaya()) {
                max = c;
            }
        }
        return max;
    }

    
    public static void tampilkanTabel(ArrayList<Cookie> data) {
        System.out.println("\n===============================================================");
        System.out.println("Nama\t| Biaya\t\t| Pendapatan\t| Laba/Rugi\t| Status");
        System.out.println("===============================================================");

        for (Cookie c : data) {
            System.out.println(
                c.getNama() +
                "\t| " + formatRp(c.getTotalBiaya()) +
                "\t| " + formatRp(c.getTotalPendapatan()) +
                "\t| " + formatRp(c.getLaba()) +
                "\t| " + c.getStatus()
            );
        }

        System.out.println("===============================================================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== APLIKASI ANALISIS JOYO COOKIES BAKERY ===");

        ArrayList<Cookie> data = inputData(input);

        tampilkanTabel(data);

        int totalLaba = hitungTotalLaba(data);
        Cookie max = cariLabaTertinggi(data);
        Cookie max1 = cariProduksiTertinggi(data);

        System.out.println("Total Laba/Rugi Toko : " + formatRp(totalLaba));

        if (max != null) {
            System.out.println("Cookies Laba Tertinggi : " + max.getNama() +
                    " (" + formatRp(max.getLaba()) + ")");
        }

        if(max1!= null) {
            System.out.println("Biaya Produksi Tertinggi : " + max1.getNama() + " (" +formatRp(max1.getTotalBiaya()) + ") ");
        }

        input.close();
    }
}
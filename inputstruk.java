import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data
        System.out.print("Masukkan Nama Kasir: ");
        String namaKasir = input.nextLine();
        System.out.print("Masukkan Nama Barang: ");
        String namaBarang = input.nextLine();
        System.out.print("Masukkan Harga: ");
        int harga = input.nextInt();
        System.out.print("Masukkan Jumlah: ");
        int jumlah = input.nextInt();
        System.out.print("Masukkan Uang Tunai: ");
        int tunai = input.nextInt();

        // Perhitungan
        int total = harga * jumlah;
        int kembali = tunai - total;
        
        // Perhitungan PPN (DPP = Total / 1.11, PPN = 11% dari DPP)
        double dpp = total / 1.11;
        double ppn = total - dpp;

        // Cetak struk dengan format Rupiah yang diperbaiki
        System.out.println("\nPT INDOMARCO PRISMATAMA");
        System.out.println("GEDUNG MENARA");
        System.out.println("INDOMARET BOULEVARD");
        System.out.println("PANTAI INDAH KAPUK");
        System.out.println("JAKARTA UTARA");
        System.out.println("NPWP 001.037.994.6-092.000");
        System.out.println();
        System.out.println("      RE. MARTADINATA 167");
        System.out.println("JL. RE. MARTADINATA NO. 167 MEKARJAYA");
        System.out.println("  KEC. BAREGBEG KAB. CIAMIS, 46274");
        System.out.println("------------------------------------------");
        System.out.printf("01.10.25-10:51/4.0.22/TK0X-14335/%s/01\n", namaKasir.toUpperCase());
        System.out.println("------------------------------------------");
        
        // Baris Barang: Nama, Qty, Harga Satuan, Total (dengan pemisah ribuan)
        System.out.printf("%-18s %-2d %,8d %,8d\n", namaBarang.toUpperCase(), jumlah, harga, total);
        System.out.println("------------------------------------------");
        
        // Total Belanja, Tunai, Kembali dengan format %,d
        System.out.printf("%-25s %,16d\n", "TOTAL BELANJA", total);
        System.out.println();
        System.out.printf("%-25s %,16d\n", "TUNAI", tunai);
        System.out.printf("%-25s %,16d\n", "KEMBALI", kembali);
        System.out.println();
        
        // Format PPN dan Harga Jual
        System.out.printf("PPN     : DPP= %,.0f PPN= %,.0f\n", dpp, ppn);
        System.out.printf("HARGA JUAL : %,d\n", total);
        System.out.println();
        
        System.out.println("            LAYANAN KONSUMEN");
        System.out.println("     SMS/WA, 0811 1500 280 TELP 1500260");
        System.out.println("          KONTAK@INDOMARET.CO.ID");
        System.out.println("           BELANJA LEBIH MUDAH DI");
        System.out.println("               KLIK INDOMARET");
        System.out.println("          GRATIS ONGKIR 1 JAM SAMPAI");

        input.close();
    }
}
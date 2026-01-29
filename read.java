import java.util.*;

class DataTariClass {
    static class Peserta {
        int id;
        String nama;
        String nim;
        String fakultas;
        String prodi;
        int tingkat;
        String tanggal;
        
        Peserta(int id, String nama, String nim, String fakultas, String prodi, int tingkat, String tanggal) {
            this.id = id;
            this.nama = nama;
            this.nim = nim;
            this.fakultas = fakultas;
            this.prodi = prodi;
            this.tingkat = tingkat;
            this.tanggal = tanggal;
        }
    }
    
    static class Mentor {
        int id;
        String nama;
        String nim;
        String fakultas;
        String prodi;
        int tingkat;
        
        Mentor(int id, String nama, String nim, String fakultas, String prodi, int tingkat) {
            this.id = id;
            this.nama = nama;
            this.nim = nim;
            this.fakultas = fakultas;
            this.prodi = prodi;
            this.tingkat = tingkat;
        }
    }
    
    static class Konsumsi {
        int id;
        String kategori;
        String jenis;
        int jumlah;
        int harga;
        String tanggal;
        
        Konsumsi(int id, String kategori, String jenis, int jumlah, int harga, String tanggal) {
            this.id = id;
            this.kategori = kategori;
            this.jenis = jenis;
            this.jumlah = jumlah;
            this.harga = harga;
            this.tanggal = tanggal;
        }
    }
    
    static class Properti {
        String namaBarang;
        int jumlah;
        String kondisi;
        int harga;
        
        Properti(String namaBarang, int jumlah, String kondisi, int harga) {
            this.namaBarang = namaBarang;
            this.jumlah = jumlah;
            this.kondisi = kondisi;
            this.harga = harga;
        }
    }
    
    static List<Peserta> daftarPeserta = new ArrayList<>();
    static List<Mentor> daftarMentor = new ArrayList<>();
    static List<Konsumsi> daftarKonsumsi = new ArrayList<>();
    static List<Properti> daftarProperti = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        initData();
        
        System.out.println("=== DATA TARI ===");
        
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Lihat Peserta");
            System.out.println("2. Lihat Mentor");
            System.out.println("3. Lihat Konsumsi");
            System.out.println("4. Lihat Properti");
            System.out.println("5. Lihat Semua");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            
            int pilihan = input.nextInt();
            input.nextLine();
            
            if (pilihan == 1) {
                lihatPeserta();
            } else if (pilihan == 2) {
                lihatMentor();
            } else if (pilihan == 3) {
                lihatKonsumsi();
            } else if (pilihan == 4) {
                lihatProperti();
            } else if (pilihan == 5) {
                lihatSemua();
            } else if (pilihan == 0) {
                System.out.println("Selesai!");
                break;
            } else {
                System.out.println("Pilihan salah!");
            }
        }
    }
    
    static void initData() {
       
        daftarPeserta.add(new Peserta(1, "Reka Febriansyah", "7020250025", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(2, "Faisal Hikayat", "7020250026", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(3, "Naufal Firmansyah", "7020250027", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(4, "Zaidan Zidnaffan", "7020250028", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(5, "Hasya Fazza", "7020250030", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(6, "Fasha Alvian", "7020250031", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(7, "Mohammad Ihsan", "7020250032", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(8, "Muhammad Fachri", "7020250033", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(9, "Fiqri Zulfikar", "7020250034", "Teknik", "SI", 1, "2024-01-15"));
        
        daftarMentor.add(new Mentor(1, "Ade Farhan", "7020250015", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(2, "Malva Riski", "7020250016", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(3, "Ahmad Nurrohman", "7020250017", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(4, "Ruly Aditia", "7020250018", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(5, "Sri Ayu", "7020250019", "Teknik", "SI", 2));
        
        daftarKonsumsi.add(new Konsumsi(1, "makanan", "Nasi Kotak", 50, 25000, "2024-01-15"));
        daftarKonsumsi.add(new Konsumsi(2, "minuman", "Air Mineral", 100, 5000, "2024-01-15"));
        
        daftarProperti.add(new Properti("Selendang Tari", 20, "Baik", 75000));
        daftarProperti.add(new Properti("Kipas Tari", 15, "Baik", 120000));
    }
    
    static void lihatPeserta() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              === PESERTA ===                               ║");
        System.out.println("╠════╦═══════════════════╦════════════════╦═══════════╦═════════╦═════╦═══════════╣");
        System.out.printf("║ %-2s ║ %-17s ║ %-14s ║ %-9s ║ %-7s ║ %-3s ║ %-9s ║%n", 
                         "ID", "NAMA", "NIM", "FAKULTAS", "PRODI", "TK", "TANGGAL");
        System.out.println("╠════╬═══════════════════╬════════════════╬═══════════╬═════════╬═════╬═══════════╣");
        
        for (Peserta p : daftarPeserta) {
            System.out.printf("║ %-2d ║ %-17s ║ %-14s ║ %-9s ║ %-7s ║ %-3d ║ %-9s ║%n", 
                            p.id, p.nama, p.nim, p.fakultas, p.prodi, p.tingkat, p.tanggal);
        }
        System.out.println("╚════╩═══════════════════╩════════════════╩═══════════╩═════════╩═════╩═══════════╝");
    }
    
    static void lihatMentor() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              === MENTOR ===                             ║");
        System.out.println("╠════╦═════════════════╦════════════════╦═══════════╦═════════╦═════╣");
        System.out.printf("║ %-2s ║ %-15s ║ %-14s ║ %-9s ║ %-7s ║ %-3s ║%n", 
                         "ID", "NAMA", "NIM", "FAKULTAS", "PRODI", "TK");
        System.out.println("╠════╬═════════════════╬════════════════╬═══════════╬═════════╬═════╣");
        
        for (Mentor m : daftarMentor) {
            System.out.printf("║ %-2d ║ %-15s ║ %-14s ║ %-9s ║ %-7s ║ %-3d ║%n", 
                            m.id, m.nama, m.nim, m.fakultas, m.prodi, m.tingkat);
        }
        System.out.println("╚════╩═════════════════╩════════════════╩═══════════╩═════════╩═════╝");
    }
    
    static void lihatKonsumsi() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                             === KONSUMSI ===                              ║");
        System.out.println("╠════╦═══════════════╦═════════════════╦═════════╦═════════════╦═══════════╣");
        System.out.printf("║ %-2s ║ %-11s ║ %-15s ║ %-7s ║ %-11s ║ %-9s ║%n", 
                         "ID", "KATEGORI", "JENIS", "JUMLAH", "HARGA", "TANGGAL");
        System.out.println("╠════╬═══════════════╬═════════════════╬═════════╬═════════════╬═══════════╣");
        
        for (Konsumsi k : daftarKonsumsi) {
            System.out.printf("║ %-2d ║ %-11s ║ %-15s ║ %-7d ║ Rp%-9d ║ %-9s ║%n", 
                            k.id, k.kategori, k.jenis, k.jumlah, k.harga, k.tanggal);
        }
        System.out.println("╚════╩═══════════════╩═════════════════╩═════════╩═════════════╩═══════════╝");
    }
    
    static void lihatProperti() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                             === PROPERTI ===                            ║");
        System.out.println("╠═══════════════════════╦═════════╦═════════════╦══════════════╣");
        System.out.printf("║ %-21s ║ %-7s ║ %-11s ║ %-12s ║%n", 
                         "NAMA BARANG", "JUMLAH", "KONDISI", "HARGA");
        System.out.println("╠═══════════════════════╬═════════╬═════════════╬══════════════╣");
        
        for (Properti p : daftarProperti) {
            System.out.printf("║ %-21s ║ %-7d ║ %-11s ║ Rp%-10d ║%n", 
                            p.namaBarang, p.jumlah, p.kondisi, p.harga);
        }
        System.out.println("╚═══════════════════════╩═════════╩═════════════╩══════════════╝");
    }
    
    static void lihatSemua() {
        lihatPeserta();
        lihatMentor();
        lihatKonsumsi();
        lihatProperti();
    }
}
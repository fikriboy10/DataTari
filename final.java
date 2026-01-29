import java.util.*;

class DataTariCRUD {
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
        int id;
        String namaBarang;
        int jumlah;
        String kondisi;
        int harga;
        
        Properti(int id, String namaBarang, int jumlah, String kondisi, int harga) {
            this.id = id;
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
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   SISTEM DATA TARI CRUD v3.0          ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║           MENU UTAMA CRUD             ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ ===== CREATE =====                     ║");
            System.out.println("║ 1. Tambah Peserta                      ║");
            System.out.println("║ 2. Tambah Mentor                       ║");
            System.out.println("║ 3. Tambah Konsumsi                     ║");
            System.out.println("║ 4. Tambah Properti                     ║");
            System.out.println("║ ===== READ =====                       ║");
            System.out.println("║ 5. Lihat Peserta                       ║");
            System.out.println("║ 6. Lihat Mentor                        ║");
            System.out.println("║ 7. Lihat Konsumsi                      ║");
            System.out.println("║ 8. Lihat Properti                      ║");
            System.out.println("║ 9. Lihat Semua Data                    ║");
            System.out.println("║ ===== UPDATE =====                     ║");
            System.out.println("║ 10. Update Peserta                     ║");
            System.out.println("║ 11. Update Mentor                      ║");
            System.out.println("║ 12. Update Konsumsi                    ║");
            System.out.println("║ 13. Update Properti                    ║");
            System.out.println("║ ===== DELETE =====                     ║");
            System.out.println("║ 14. Hapus Peserta                      ║");
            System.out.println("║ 15. Hapus Mentor                       ║");
            System.out.println("║ 16. Hapus Konsumsi                     ║");
            System.out.println("║ 17. Hapus Properti                     ║");
            System.out.println("║ 0. Keluar                              ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine();
            
            switch(pilihan) {
                // ===== CREATE =====
                case 1: tambahPeserta(); break;
                case 2: tambahMentor(); break;
                case 3: tambahKonsumsi(); break;
                case 4: tambahProperti(); break;
                // ===== READ =====
                case 5: lihatPeserta(); break;
                case 6: lihatMentor(); break;
                case 7: lihatKonsumsi(); break;
                case 8: lihatProperti(); break;
                case 9: lihatSemua(); break;
                // ===== UPDATE =====
                case 10: updatePeserta(); break;
                case 11: updateMentor(); break;
                case 12: updateKonsumsi(); break;
                case 13: updateProperti(); break;
                // ===== DELETE =====
                case 14: deletePeserta(); break;
                case 15: deleteMentor(); break;
                case 16: deleteKonsumsi(); break;
                case 17: deleteProperti(); break;
                // ===== EXIT =====
                case 0:
                    System.out.println("\n╔════════════════════════════════════════╗");
                    System.out.println("║  Terima kasih telah menggunakan sistem ║");
                    System.out.println("╚════════════════════════════════════════╝");
                    return;
                default:
                    System.out.println("✗ Pilihan tidak valid!");
            }
        }
    }
    
    static void initData() {
        daftarPeserta.add(new Peserta(1, "Reka Febriansyah", "7020250025", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(2, "Faisal Hikayat", "7020250026", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(3, "Naufal Firmansyah", "7020250027", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(4, "Zaidan Zidnaffan", "7020250028", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(5, "Hasya Fazza", "7020250030", "Teknik", "SI", 1, "2024-01-15"));
        
        daftarMentor.add(new Mentor(1, "Ade Farhan", "7020250015", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(2, "Malva Riski", "7020250016", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(3, "Ahmad Nurrohman", "7020250017", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(4, "Ruly Aditia", "7020250018", "Teknik", "SI", 2));
        daftarMentor.add(new Mentor(5, "Sri Ayu", "7020250019", "Teknik", "SI", 2));
        
        daftarKonsumsi.add(new Konsumsi(1, "makanan", "Nasi Kotak", 50, 25000, "2024-01-15"));
        daftarKonsumsi.add(new Konsumsi(2, "minuman", "Air Mineral", 100, 5000, "2024-01-15"));
        
        daftarProperti.add(new Properti(1, "Selendang Tari", 20, "Baik", 75000));
        daftarProperti.add(new Properti(2, "Kipas Tari", 15, "Baik", 120000));
    }
    
    // ==================== CREATE METHODS ====================
    
    static void tambahPeserta() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA PESERTA              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("ID: "); int id = input.nextInt(); input.nextLine();
        System.out.print("Nama: "); String nama = input.nextLine();
        System.out.print("NIM: "); String nim = input.nextLine();
        System.out.print("Fakultas: "); String fakultas = input.nextLine();
        System.out.print("Prodi: "); String prodi = input.nextLine();
        System.out.print("Tingkat: "); int tingkat = input.nextInt(); input.nextLine();
        System.out.print("Tanggal (YYYY-MM-DD): "); String tanggal = input.nextLine();
        daftarPeserta.add(new Peserta(id, nama, nim, fakultas, prodi, tingkat, tanggal));
        System.out.println("✅ Data peserta berhasil ditambahkan!");
    }
    
    static void tambahMentor() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA MENTOR               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("ID: "); int id = input.nextInt(); input.nextLine();
        System.out.print("Nama: "); String nama = input.nextLine();
        System.out.print("NIM: "); String nim = input.nextLine();
        System.out.print("Fakultas: "); String fakultas = input.nextLine();
        System.out.print("Prodi: "); String prodi = input.nextLine();
        System.out.print("Tingkat: "); int tingkat = input.nextInt(); input.nextLine();
        daftarMentor.add(new Mentor(id, nama, nim, fakultas, prodi, tingkat));
        System.out.println("✅ Data mentor berhasil ditambahkan!");
    }
    
    static void tambahKonsumsi() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA KONSUMSI             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("ID: "); int id = input.nextInt(); input.nextLine();
        System.out.print("Kategori (makanan/minuman): "); String kategori = input.nextLine();
        System.out.print("Jenis: "); String jenis = input.nextLine();
        System.out.print("Jumlah: "); int jumlah = input.nextInt(); input.nextLine();
        System.out.print("Harga: "); int harga = input.nextInt(); input.nextLine();
        System.out.print("Tanggal (YYYY-MM-DD): "); String tanggal = input.nextLine();
        daftarKonsumsi.add(new Konsumsi(id, kategori, jenis, jumlah, harga, tanggal));
        System.out.println("✅ Data konsumsi berhasil ditambahkan!");
    }
    
    static void tambahProperti() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA PROPERTI             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("ID: "); int id = input.nextInt(); input.nextLine();
        System.out.print("Nama Barang: "); String namaBarang = input.nextLine();
        System.out.print("Jumlah: "); int jumlah = input.nextInt(); input.nextLine();
        System.out.print("Kondisi: "); String kondisi = input.nextLine();
        System.out.print("Harga: "); int harga = input.nextInt(); input.nextLine();
        daftarProperti.add(new Properti(id, namaBarang, jumlah, kondisi, harga));
        System.out.println("✅ Data properti berhasil ditambahkan!");
    }
    
    // ==================== READ METHODS ====================
    
    static void lihatPeserta() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              === PESERTA ===                               ║");
        System.out.println("╠════╦═══════════════════╦════════════════╦═══════════╦═════════╦═════╦═══════════╣");
        System.out.printf("║ %-2s ║ %-17s ║ %-14s ║ %-9s ║ %-7s ║ %-3s ║ %-9s ║%n", "ID", "NAMA", "NIM", "FAKULTAS", "PRODI", "TK", "TANGGAL");
        System.out.println("╠════╬═══════════════════╬════════════════╬═══════════╬═════════╬═════╬═══════════╣");
        for (Peserta p : daftarPeserta) {
            System.out.printf("║ %-2d ║ %-17s ║ %-14s ║ %-9s ║ %-7s ║ %-3d ║ %-9s ║%n", p.id, p.nama, p.nim, p.fakultas, p.prodi, p.tingkat, p.tanggal);
        }
        System.out.println("╚════╩═══════════════════╩════════════════╩═══════════╩═════════╩═════╩═══════════╝");
    }
    
    static void lihatMentor() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              === MENTOR ===                             ║");
        System.out.println("╠════╦═════════════════╦════════════════╦═══════════╦═════════╦═════╣");
        System.out.printf("║ %-2s ║ %-15s ║ %-14s ║ %-9s ║ %-7s ║ %-3s ║%n", "ID", "NAMA", "NIM", "FAKULTAS", "PRODI", "TK");
        System.out.println("╠════╬═════════════════╬════════════════╬═══════════╬═════════╬═════╣");
        for (Mentor m : daftarMentor) {
            System.out.printf("║ %-2d ║ %-15s ║ %-14s ║ %-9s ║ %-7s ║ %-3d ║%n", m.id, m.nama, m.nim, m.fakultas, m.prodi, m.tingkat);
        }
        System.out.println("╚════╩═════════════════╩════════════════╩═══════════╩═════════╩═════╝");
    }
    
    static void lihatKonsumsi() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                             === KONSUMSI ===                              ║");
        System.out.println("╠════╦═══════════════╦═════════════════╦═════════╦═════════════╦═══════════╣");
        System.out.printf("║ %-2s ║ %-11s ║ %-15s ║ %-7s ║ %-11s ║ %-9s ║%n", "ID", "KATEGORI", "JENIS", "JUMLAH", "HARGA", "TANGGAL");
        System.out.println("╠════╬═══════════════╬═════════════════╬═════════╬═════════════╬═══════════╣");
        for (Konsumsi k : daftarKonsumsi) {
            System.out.printf("║ %-2d ║ %-11s ║ %-15s ║ %-7d ║ Rp%-9d ║ %-9s ║%n", k.id, k.kategori, k.jenis, k.jumlah, k.harga, k.tanggal);
        }
        System.out.println("╚════╩═══════════════╩═════════════════╩═════════╩═════════════╩═══════════╝");
    }
    
    static void lihatProperti() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                             === PROPERTI ===                            ║");
        System.out.println("╠════╦═════════════════╦═════════╦═════════════╦══════════════╣");
        System.out.printf("║ %-2s ║ %-15s ║ %-7s ║ %-11s ║ %-12s ║%n", "ID", "NAMA BARANG", "JML", "KONDISI", "HARGA");
        System.out.println("╠════╬═════════════════╬═════════╬═════════════╬══════════════╣");
        for (Properti p : daftarProperti) {
            System.out.printf("║ %-2d ║ %-15s ║ %-7d ║ %-11s ║ Rp%-10d ║%n", p.id, p.namaBarang, p.jumlah, p.kondisi, p.harga);
        }
        System.out.println("╚════╩═════════════════╩═════════╩═════════════╩══════════════╝");
    }
    
    static void lihatSemua() {
        lihatPeserta();
        lihatMentor();
        lihatKonsumsi();
        lihatProperti();
    }
    
    // ==================== UPDATE METHODS ====================
    
    static void updatePeserta() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       UPDATE DATA PESERTA              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan diubah: "); int id = input.nextInt(); input.nextLine();
        for (Peserta p : daftarPeserta) {
            if (p.id == id) {
                System.out.println("\n📝 Data sebelum update: Nama: " + p.nama + " | NIM: " + p.nim);
                System.out.print("Nama baru: "); p.nama = input.nextLine();
                System.out.print("NIM baru: "); p.nim = input.nextLine();
                System.out.print("Fakultas baru: "); p.fakultas = input.nextLine();
                System.out.print("Prodi baru: "); p.prodi = input.nextLine();
                System.out.print("Tingkat baru: "); p.tingkat = input.nextInt(); input.nextLine();
                System.out.print("Tanggal baru (YYYY-MM-DD): "); p.tanggal = input.nextLine();
                System.out.println("✅ Data peserta berhasil diupdate!");
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    static void updateMentor() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       UPDATE DATA MENTOR               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan diubah: "); int id = input.nextInt(); input.nextLine();
        for (Mentor m : daftarMentor) {
            if (m.id == id) {
                System.out.println("\n📝 Data sebelum update: Nama: " + m.nama);
                System.out.print("Nama baru: "); m.nama = input.nextLine();
                System.out.print("NIM baru: "); m.nim = input.nextLine();
                System.out.print("Fakultas baru: "); m.fakultas = input.nextLine();
                System.out.print("Prodi baru: "); m.prodi = input.nextLine();
                System.out.print("Tingkat baru: "); m.tingkat = input.nextInt(); input.nextLine();
                System.out.println("✅ Data mentor berhasil diupdate!");
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    static void updateKonsumsi() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       UPDATE DATA KONSUMSI             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan diubah: "); int id = input.nextInt(); input.nextLine();
        for (Konsumsi k : daftarKonsumsi) {
            if (k.id == id) {
                System.out.println("\n📝 Data sebelum update: Jenis: " + k.jenis);
                System.out.print("Kategori baru: "); k.kategori = input.nextLine();
                System.out.print("Jenis baru: "); k.jenis = input.nextLine();
                System.out.print("Jumlah baru: "); k.jumlah = input.nextInt(); input.nextLine();
                System.out.print("Harga baru: "); k.harga = input.nextInt(); input.nextLine();
                System.out.print("Tanggal baru (YYYY-MM-DD): "); k.tanggal = input.nextLine();
                System.out.println("✅ Data konsumsi berhasil diupdate!");
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    static void updateProperti() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       UPDATE DATA PROPERTI             ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan diubah: "); int id = input.nextInt(); input.nextLine();
        for (Properti p : daftarProperti) {
            if (p.id == id) {
                System.out.println("\n📝 Data sebelum update: " + p.namaBarang);
                System.out.print("Nama barang baru: "); p.namaBarang = input.nextLine();
                System.out.print("Jumlah baru: "); p.jumlah = input.nextInt(); input.nextLine();
                System.out.print("Kondisi baru: "); p.kondisi = input.nextLine();
                System.out.print("Harga baru: "); p.harga = input.nextInt(); input.nextLine();
                System.out.println("✅ Data properti berhasil diupdate!");
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    // ==================== DELETE METHODS ====================
    
    static void deletePeserta() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HAPUS DATA PESERTA               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan dihapus: "); int id = input.nextInt(); input.nextLine();
        Iterator<Peserta> it = daftarPeserta.iterator();
        while (it.hasNext()) {
            Peserta p = it.next();
            if (p.id == id) {
                System.out.println("\n📋 Data yang akan dihapus: " + p.nama + " (" + p.nim + ")");
                System.out.print("Yakin? (Y/N): "); String k = input.nextLine().toUpperCase();
                if (k.equals("Y")) { it.remove(); System.out.println("✅ Data peserta berhasil dihapus!"); }
                else { System.out.println("❌ Dibatalkan!"); }
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    static void deleteMentor() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HAPUS DATA MENTOR                ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan dihapus: "); int id = input.nextInt(); input.nextLine();
        Iterator<Mentor> it = daftarMentor.iterator();
        while (it.hasNext()) {
            Mentor m = it.next();
            if (m.id == id) {
                System.out.println("\n📋 Data yang akan dihapus: " + m.nama);
                System.out.print("Yakin? (Y/N): "); String k = input.nextLine().toUpperCase();
                if (k.equals("Y")) { it.remove(); System.out.println("✅ Data mentor berhasil dihapus!"); }
                else { System.out.println("❌ Dibatalkan!"); }
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    static void deleteKonsumsi() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HAPUS DATA KONSUMSI              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan dihapus: "); int id = input.nextInt(); input.nextLine();
        Iterator<Konsumsi> it = daftarKonsumsi.iterator();
        while (it.hasNext()) {
            Konsumsi k = it.next();
            if (k.id == id) {
                System.out.println("\n📋 Data yang akan dihapus: " + k.jenis);
                System.out.print("Yakin? (Y/N): "); String conf = input.nextLine().toUpperCase();
                if (conf.equals("Y")) { it.remove(); System.out.println("✅ Data konsumsi berhasil dihapus!"); }
                else { System.out.println("❌ Dibatalkan!"); }
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
    
    static void deleteProperti() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HAPUS DATA PROPERTI              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Masukkan ID yang akan dihapus: "); int id = input.nextInt(); input.nextLine();
        Iterator<Properti> it = daftarProperti.iterator();
        while (it.hasNext()) {
            Properti p = it.next();
            if (p.id == id) {
                System.out.println("\n📋 Data yang akan dihapus: " + p.namaBarang);
                System.out.print("Yakin? (Y/N): "); String k = input.nextLine().toUpperCase();
                if (k.equals("Y")) { it.remove(); System.out.println("✅ Data properti berhasil dihapus!"); }
                else { System.out.println("❌ Dibatalkan!"); }
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
}
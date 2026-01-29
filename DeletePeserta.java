import java.util.*;

public class DeletePeserta {
    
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
    
    static List<Peserta> daftarPeserta = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        initData();
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    DELETE PESERTA                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║              MENU UTAMA               ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Lihat Peserta                       ║");
            System.out.println("║ 2. Hapus Peserta                       ║");
            System.out.println("║ 0. Keluar                              ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine();
            
            switch(pilihan) {
                case 1:
                    lihatPeserta();
                    break;
                case 2:
                    deletePeserta();
                    break;
                case 0:
                    System.out.println("\n╔════════════════════════════════════════╗");
                    System.out.println("║  Program selesai! Terima kasih!        ║");
                    System.out.println("╚════════════════════════════════════════╝");
                    return;
                default:
                    System.out.println("✗ Pilihan tidak valid!");
            }
        }
    }
    
    static void initData() {
        daftarPeserta.add(new Peserta(1, "Sany Kusumadipraja", "7020250024", "Teknik", "SI", 2, "2024-01-15"));
        daftarPeserta.add(new Peserta(2, "Reka Febriansyah", "7020250025", "Teknik", "SI", 2, "2024-01-15"));
        daftarPeserta.add(new Peserta(3, "Faisal Hikayat", "7020250026", "Teknik", "SI", 2, "2024-01-15"));
        daftarPeserta.add(new Peserta(4, "Naufal Firmansyah", "7020250027", "Teknik", "SI", 2, "2024-01-15"));
        daftarPeserta.add(new Peserta(5, "Zaidan Zidnaffan", "7020250028", "Teknik", "SI", 2, "2024-01-15"));
    }
    
    
    
    static void lihatPeserta() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         === PESERTA ===                             ║");
        System.out.println("╠════╦═══════════════════╦════════════╦═══════════╦═════════╦════════╣");
        System.out.printf("║ %-2s ║ %-17s ║ %-10s ║ %-9s ║ %-7s ║ %-6s ║%n", "ID", "NAMA", "NIM", "FAKULTAS", "PRODI", "TGL");
        System.out.println("╠════╬═══════════════════╬════════════╬═══════════╬═════════╬════════╣");
        
        if (daftarPeserta.isEmpty()) {
            System.out.println("║                    Data kosong!                                  ║");
        } else {
            for (Peserta p : daftarPeserta) {
                System.out.printf("║ %-2d ║ %-17s ║ %-10s ║ %-9s ║ %-7s ║ %-6s ║%n", 
                                p.id, p.nama, p.nim, p.fakultas, p.prodi, p.tanggal);
            }
        }
        System.out.println("╚════╩═══════════════════╩════════════╩═══════════╩═════════╩════════╝");
    }
    
    
    
    static void deletePeserta() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HAPUS DATA PESERTA               ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.print("Masukkan ID yang akan dihapus: ");
        int id = input.nextInt();
        input.nextLine();
        
        Iterator<Peserta> iterator = daftarPeserta.iterator();
        while (iterator.hasNext()) {
            Peserta p = iterator.next();
            if (p.id == id) {
                System.out.println("\n📋 Data yang akan dihapus:");
                System.out.println("   ID       : " + p.id);
                System.out.println("   Nama     : " + p.nama);
                System.out.println("   NIM      : " + p.nim);
                System.out.println("   Fakultas : " + p.fakultas);
                System.out.println("   Prodi    : " + p.prodi);
                System.out.println("   Tingkat  : " + p.tingkat);
                System.out.println("   Tanggal  : " + p.tanggal);
                
                System.out.print("\n⚠️  Yakin ingin menghapus? (Y/N): ");
                String konfirmasi = input.nextLine().toUpperCase();
                
                if (konfirmasi.equals("Y")) {
                    iterator.remove();
                    System.out.println("✅ Data peserta berhasil dihapus!");
                    System.out.println("\n📊 Data sekarang ada " + daftarPeserta.size() + " peserta");
                } else {
                    System.out.println("❌ Penghapusan dibatalkan!");
                }
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
}
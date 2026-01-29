import java.util.*;

public class UpdatePeserta {
    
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
        System.out.println("║    UPDATE PESERTA                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║              MENU UTAMA               ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Lihat Peserta                       ║");
            System.out.println("║ 2. Update Peserta                      ║");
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
                    updatePeserta();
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
        daftarPeserta.add(new Peserta(1, "Reka Febriansyah", "7020250025", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(2, "Faisal Hikayat", "7020250026", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(3, "Naufal Firmansyah", "7020250027", "Teknik", "SI", 1, "2024-01-15"));
        daftarPeserta.add(new Peserta(4, "Zaidan Zidnaffan", "7020250028", "Teknik", "SI", 1, "2024-01-15"));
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
    
    static void updatePeserta() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       UPDATE DATA PESERTA              ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.print("Masukkan ID yang akan diubah: ");
        int id = input.nextInt();
        input.nextLine();
        
        for (Peserta p : daftarPeserta) {
            if (p.id == id) {
                System.out.println("\n📝 Data sebelum update:");
                System.out.println("   ID       : " + p.id);
                System.out.println("   Nama     : " + p.nama);
                System.out.println("   NIM      : " + p.nim);
                System.out.println("   Fakultas : " + p.fakultas);
                System.out.println("   Prodi    : " + p.prodi);
                System.out.println("   Tingkat  : " + p.tingkat);
                System.out.println("   Tanggal  : " + p.tanggal);
                
                System.out.println("\n✏️  Input data baru:");
                System.out.print("Nama baru: ");
                p.nama = input.nextLine();
                
                System.out.print("NIM baru: ");
                p.nim = input.nextLine();
                
                System.out.print("Fakultas baru: ");
                p.fakultas = input.nextLine();
                
                System.out.print("Prodi baru: ");
                p.prodi = input.nextLine();
                
                System.out.print("Tingkat baru: ");
                p.tingkat = input.nextInt();
                input.nextLine();
                
                System.out.print("Tanggal baru (YYYY-MM-DD): ");
                p.tanggal = input.nextLine();
                
                System.out.println("\n✅ Data peserta berhasil diupdate!");
                System.out.println("\n📝 Data setelah update:");
                System.out.println("   ID       : " + p.id);
                System.out.println("   Nama     : " + p.nama);
                System.out.println("   NIM      : " + p.nim);
                System.out.println("   Fakultas : " + p.fakultas);
                System.out.println("   Prodi    : " + p.prodi);
                System.out.println("   Tingkat  : " + p.tingkat);
                System.out.println("   Tanggal  : " + p.tanggal);
                return;
            }
        }
        System.out.println("❌ Data tidak ditemukan!");
    }
}
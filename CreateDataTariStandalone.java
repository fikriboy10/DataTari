import java.util.*;
import java.time.LocalDate;


class CreateDataTariClass {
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
        System.out.println("║           SISTEM DATA TARI          ");
        System.out.println("╚════════════════════════════════════════╝");
        
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║              MENU UTAMA               ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Tambah Peserta                      ║");
            System.out.println("║ 2. Tambah Mentor                       ║");
            System.out.println("║ 3. Tambah Konsumsi                     ║");
            System.out.println("║ 4. Tambah Properti                     ║");
            System.out.println("║ 0. Keluar                              ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine();
            
            switch(pilihan) {
                case 1:
                    tambahPeserta(input);
                    break;
                case 2:
                    tambahMentor(input);
                    break;
                case 3:
                    tambahKonsumsi(input);
                    break;
                case 4:
                    tambahProperti(input);
                    break;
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
        
        daftarProperti.add(new Properti(1, "Selendang Tari", 20, "Baik", 75000));
        daftarProperti.add(new Properti(2, "Kipas Tari", 15, "Baik", 120000));
    }
    
    static void tambahPeserta(Scanner input) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA PESERTA              ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();
        
        System.out.print("Nama: ");
        String nama = input.nextLine();
        
        System.out.print("NIM: ");
        String nim = input.nextLine();
        
        System.out.print("Fakultas: ");
        String fakultas = input.nextLine();
        
        System.out.print("Prodi: ");
        String prodi = input.nextLine();
        
        System.out.print("Tingkat: ");
        int tingkat = input.nextInt();
        input.nextLine();
        
        System.out.print("Tanggal (YYYY-MM-DD): ");
        String tanggal = input.nextLine();
        
        daftarPeserta.add(new Peserta(id, nama, nim, fakultas, prodi, tingkat, tanggal));
        System.out.println("✅ Data peserta berhasil ditambahkan!");
    }
    
    static void tambahMentor(Scanner input) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA MENTOR               ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();
        
        System.out.print("Nama: ");
        String nama = input.nextLine();
        
        System.out.print("NIM: ");
        String nim = input.nextLine();
        
        System.out.print("Fakultas: ");
        String fakultas = input.nextLine();
        
        System.out.print("Prodi: ");
        String prodi = input.nextLine();
        
        System.out.print("Tingkat: ");
        int tingkat = input.nextInt();
        input.nextLine();
        
        daftarMentor.add(new Mentor(id, nama, nim, fakultas, prodi, tingkat));
        System.out.println("✅ Data mentor berhasil ditambahkan!");
    }
    
    static void tambahKonsumsi(Scanner input) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA KONSUMSI             ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();
        
        System.out.print("Kategori (makanan/minuman): ");
        String kategori = input.nextLine();
        
        System.out.print("Jenis: ");
        String jenis = input.nextLine();
        
        System.out.print("Jumlah: ");
        int jumlah = input.nextInt();
        input.nextLine();
        
        System.out.print("Harga: ");
        int harga = input.nextInt();
        input.nextLine();
        
        System.out.print("Tanggal (YYYY-MM-DD): ");
        String tanggal = input.nextLine();
        
        daftarKonsumsi.add(new Konsumsi(id, kategori, jenis, jumlah, harga, tanggal));
        System.out.println("✅ Data konsumsi berhasil ditambahkan!");
    }
    
    static void tambahProperti(Scanner input) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       TAMBAH DATA PROPERTI             ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();
        
        System.out.print("Nama Barang: ");
        String namaBarang = input.nextLine();
        
        System.out.print("Jumlah: ");
        int jumlah = input.nextInt();
        input.nextLine();
        
        System.out.print("Kondisi: ");
        String kondisi = input.nextLine();
        
        System.out.print("Harga: ");
        int harga = input.nextInt();
        input.nextLine();
        
        daftarProperti.add(new Properti(id, namaBarang, jumlah, kondisi, harga));
        System.out.println("✅ Data properti berhasil ditambahkan!");
    }
}
public class donasi {
    public static void main(String[] args) {
        
        int totalMahasiswa = 50;
        int kasDiharapkan = 2000;
        int targetDonasi = 100000;
        
        int lakiLakiBayar1000 = 5;
        int perempuanBayar5000 = 5;
        int mahasiswaNormal = totalMahasiswa - lakiLakiBayar1000 - perempuanBayar5000;
        
        int kasDariLakiLaki = lakiLakiBayar1000 * 1000;
        int kasDariPerempuan = perempuanBayar5000 * 5000;
        int kasDariMahasiswaNormal = mahasiswaNormal * kasDiharapkan;
        
        int totalKasTerkumpul = kasDariLakiLaki + kasDariPerempuan + kasDariMahasiswaNormal;
        
        boolean semuaBayarSesuai = (lakiLakiBayar1000 == 0 && perempuanBayar5000 == 0);
        boolean tercapaiTarget = totalKasTerkumpul >= targetDonasi;
        boolean melebihi = totalKasTerkumpul > targetDonasi;
        boolean kurangDariTarget = !tercapaiTarget;
        
        System.out.println();
        System.out.println("-- KAS DONASI BENCANA BANJIR SUMATRA --");
        System.out.println("Mahasiswa Sistem Informasi Angkatan 25");
        System.out.println();
        
        System.out.println("Data Pengumpulan:");
        System.out.println("Total Mahasiswa: " + totalMahasiswa + " orang");
        System.out.println("Kas diharapkan: Rp " + kasDiharapkan + " per mahasiswa");
        System.out.println("Target donasi: Rp " + targetDonasi);
        System.out.println();
        
        System.out.println("Rincian Pembayaran:");
        System.out.println("- Laki-laki: " + lakiLakiBayar1000 + " orang x Rp 1000 = Rp " + kasDariLakiLaki);
        System.out.println("- Perempuan: " + perempuanBayar5000 + " orang x Rp 5000 = Rp " + kasDariPerempuan);
        System.out.println("- Lainnya: " + mahasiswaNormal + " orang x Rp 2000 = Rp " + kasDariMahasiswaNormal);
        System.out.println();
        
        System.out.println("TOTAL KAS TERKUMPUL: Rp " + totalKasTerkumpul);
        System.out.println();
        
        System.out.println("Semua bayar sesuai: " + semuaBayarSesuai);
        System.out.println("Tercapai target: " + tercapaiTarget);
        System.out.println("Melebihi target: " + melebihi);
        System.out.println("Kurang dari target: " + kurangDariTarget);
        System.out.println();
        
        if (semuaBayarSesuai && totalKasTerkumpul == targetDonasi) {
            System.out.println("STATUS: Uang terkumpul semua!");
            System.out.println("Semua membayar sesuai harapan.");
            
        } else if (tercapaiTarget && melebihi) {
            int selisih = totalKasTerkumpul - targetDonasi;
            System.out.println("STATUS: MAHASISWA SISTEM INFORMASI HEBAT!");
            System.out.println("Donasi melebihi target sebesar Rp " + selisih);
            
        } else if (!tercapaiTarget || kurangDariTarget) {
            int kekurangan = targetDonasi - totalKasTerkumpul;
            System.out.println("STATUS: Belum mencapai target");
            System.out.println("Kekurangan: Rp " + kekurangan);
        }
        
        System.out.println(); 
    }
}
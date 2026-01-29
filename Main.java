public class Main {
    public static void main(String[] args) {
        
        int jumlahFakultas = 7;
        int jumlahProdi = 20;
        int syaratFakultasUnggul = 3;
        int syaratProdiUnggul = 5;
        
        int teknik = 3;
        int ekonomi = 2;
        int fkip = 5;
        int pertanian = 1;
        int hukum = 1;
        int fisip = 1;
        int fikes = 2;
        
        boolean teknikUnggul = (teknik >= 2);
        boolean ekonomiUnggul = (ekonomi >= 2);
        boolean fkipUnggul = (fkip >= 2);
        boolean pertanianUnggul = (pertanian >= 2);
        boolean hukumUnggul = (hukum >= 2);
        boolean fisipUnggul = (fisip >= 2);
        boolean fikesUnggul = (fikes >= 2);
        
        
        int hitungFakultasUnggul = 0;
        if(teknikUnggul) hitungFakultasUnggul++;
        if(ekonomiUnggul) hitungFakultasUnggul++;
        if(fkipUnggul) hitungFakultasUnggul++;
        if(pertanianUnggul) hitungFakultasUnggul++;
        if(hukumUnggul) hitungFakultasUnggul++;
        if(fisipUnggul) hitungFakultasUnggul++;
        if(fikesUnggul) hitungFakultasUnggul++;
        
        
        int hitungProdiUnggul = teknik + ekonomi + fkip + pertanian + hukum + fisip + fikes;
        
        
        double rataProdi = (double) hitungProdiUnggul / hitungFakultasUnggul;
        
        System.out.println();
        System.out.println("Sistem Akreditasi Kampus UNIGAL");
        System.out.println("--------------------------------------------------");
        
        System.out.println("Total Fakultas       : " + jumlahFakultas);
        System.out.println("Total Prodi          : " + jumlahProdi);
        System.out.println("--------------------------------------------------");
        System.out.println("Fakultas Teknik      : " + teknik + " prodi unggul -> Unggul: " + teknikUnggul);
        System.out.println("Fakultas Ekonomi     : " + ekonomi + " prodi unggul -> Unggul: " + ekonomiUnggul);
        System.out.println("FKIP                 : " + fkip + " prodi unggul -> Unggul: " + fkipUnggul);
        System.out.println("Fakultas Pertanian   : " + pertanian + " prodi unggul -> Unggul: " + pertanianUnggul);
        System.out.println("Fakultas Hukum       : " + hukum + " prodi unggul -> Unggul: " + hukumUnggul);
        System.out.println("FISIP                : " + fisip + " prodi unggul -> Unggul: " + fisipUnggul);
        System.out.println("FIKES                : " + fikes + " prodi unggul -> Unggul: " + fikesUnggul);
        System.out.println("--------------------------------------------------");
        System.out.println("Fakultas Unggul      : " + hitungFakultasUnggul);
        System.out.println("Prodi Unggul         : " + hitungProdiUnggul);
        System.out.println();
        System.out.println("Rata-rata prodi unggul per fakultas unggul: " + rataProdi);
        System.out.println();
        
        if(hitungFakultasUnggul >= syaratFakultasUnggul && hitungProdiUnggul >= syaratProdiUnggul){
            System.out.println("Kesimpulan: Kampus Berstatus UNGGUL.");
        }else if(hitungFakultasUnggul >= 1 && hitungProdiUnggul >= 3){
            System.out.println("Kesimpulan: Kampus Berstatus BERKEMBANG.");
        }else{
            System.out.println("Kesimpulan: Kampus Berstatus MENENGAH.");
        }
    }
}
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List; 

class Main {
    static class Pencegahan {
        int id;
        String topografi;
        String wilayah;
        String cuaca;

        Pencegahan(int id, String topografi, String wilayah, String cuaca) {
            this.id = id;
            this.topografi = topografi;
            this.wilayah = wilayah;
            this.cuaca = cuaca;
        }
    }

    static List<Pencegahan> pencegahan = new ArrayList<>();

    static void tampilkanData(List<Pencegahan> data) {
        System.out.println("Daftar Pencegahan:");
        System.out.println("---------------------------------------------");
        
        System.out.printf("%-5s %-15s %-15s %-10s%n", "ID", "TOPOGRAFI", "WILAYAH", "CUACA");
        System.out.println("---------------------------------------------");
        for (Pencegahan cegah : data) {
            
            System.out.printf("%-5d %-15s %-15s %-10s%n", cegah.id, cegah.topografi, cegah.wilayah, cegah.cuaca); 
        }
        System.out.println("---------------------------------------------");         
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        pencegahan.add(new Pencegahan(1, "Bahaya", "Bandung", "Ekstrim"));
        tampilkanData(pencegahan);
        
        
    }
}
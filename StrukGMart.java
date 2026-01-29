import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StrukGMart {

    public static void main(String[] args) {

        DecimalFormat df = new DecimalFormat("#,###");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        Date now = new Date();
        System.out.println();
        System.out.println("         G Mart");
        System.out.println(" Dsn. Lintungpaku RT/RW 02/16");
        System.out.println("     Karangpawitan - Kawali");
        System.out.println("       STRUK S025115561");
        System.out.println(" Admin : A      " + sdf.format(now));
        System.out.println("--------------------------------");

        
        System.out.println("HYDROM COCO VTA-D 330ML");
        System.out.printf("   1 PCS  X %8s %8s\n",
                df.format(9800), df.format(9800));

        
        System.out.println("MAKARIZO SHAMPOO ROYAL JELLY 10ML");
        System.out.printf("   1 BAND X %8s %8s\n",
                df.format(5200), df.format(5200));

        System.out.println("--------------------------------");

        int total = 15000;
        int bayar = 20000;
        int kembalian = bayar - total;

        System.out.printf("       Total        : %10s\n", df.format(total));
        System.out.printf("       Bayar Tunai  : %10s\n", df.format(bayar));
        System.out.printf("       KEMBALIAN    : %10s\n", df.format(kembalian));

        System.out.println("\n *** TERIMAKASIH ***");
    }
}

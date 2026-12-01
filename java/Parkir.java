import java.util.Scanner;

public class Parkir {
    public static void main(String[] args) {
        Scanner parkir = new Scanner(System.in);

        int motor = 0;
        int mobil = 0;
        int total = 0;
        int jumlah = 0;
        String ulang;
        System.out.println("================================================");
        System.out.println("              PARKIR KAMPUS UISI");
        System.out.println("================================================");
       
         do{
        System.out.print("---Kendaraan ke- " + (jumlah + 1) + "---" );
        System.out.print(" Jenis (1 = Motor, 2 = Mobil) : ");
        int jenis = parkir.nextInt();
        System.out.print("Lama Parkir (Jam) : ");
        int jam = parkir.nextInt();
        parkir.nextLine();
        int harga = 0;
        if (jenis == 1) {
            jumlah++;
            motor++;
            harga = (jam - 1) * 2000;
            if (harga > 10000) {
                harga = 10000;
            }
                System.out.print("Biaya Parkir Motor : Rp " + harga);
            } else if (jenis == 2) {
                jumlah++;
                mobil++;
                harga = jam * 4000;
                if (harga > 25000) {
                    harga = 25000;
                } 
                System.out.println("Biaya Parkir Mobil : Rp " + harga);
            } else {
                System.out.print("Jenis Kendaraan Tidak Valid");

            }
            total = total + harga;
            System.out.print("Ada Kendaraan Lagi? (YES/NO) : ");
            ulang = parkir.nextLine();
        } while (ulang.equalsIgnoreCase("YES"));
        System.out.println("\n------------------------------------------------");
        System.out.println("            REKAP PARKIR HARI INI               ");
        System.out.println("------------------------------------------------");
        System.out.println("Jumlah Kendaraan : " + jumlah);
        System.out.println("Motor : " + motor);
        System.out.println("Mobil : " + mobil);
        System.out.println("Total Pendapatan : Rp " + total);
        System.out.println("Rata-rata/kendaraan : Rp " + (total / jumlah));
        System.out.println("-------------------------------------------");
        parkir.close();
    }
}

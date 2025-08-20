import java.util.Scanner;

public class PerhitunganDiskon {
    public static void main(String[] args) {
        double totalBeli,diskon,hargaAkhir,bayar,kembalian;
 
        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Total Pembelian: ");
        totalBeli = input.nextDouble();

        if(totalBeli > 500000){
            System.out.println("Mendapat Diskon 20%");
            diskon = (0.2)*totalBeli;
        }else if(totalBeli > 300000){
            System.out.println("Mendapat Diskon 15%");
            diskon = (0.15)*totalBeli;
        }else if(totalBeli > 100000){
            System.out.println("Mendapat Diskon 10%");
            diskon = (0.1)*totalBeli;
        }else{
            System.out.println("tidak ada diskon");
            diskon=0;
        }

        hargaAkhir = totalBeli - diskon;
        System.out.println("Harga Akhir "+hargaAkhir);
        System.out.println("Masukan Pembayaran ");
        bayar = input.nextDouble();
        kembalian = bayar - hargaAkhir;
        System.out.println("Kembalian anda: "+kembalian);
    }
    
}

import java.util.Scanner;

public class PercabanganSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan Warna Lampu");
        String lampu = input.next();

        switch (lampu) {
            case "merah" :
            System.out.println("anda harus  berhenti");      
                break;

            case "kuning" :
            System.out.println("anda siap siap yaa");
                break;

            case "hijau" :
            System.out.println("jalan yaa");
                break;
            
            default:
            System.out.println("salah ketik yaa");
                throw new AssertionError();
        }
    }
    
}

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        String nama = "ruswan";
        int sks = 2;
        double ipk = 4.8;
        boolean islulus = false;

        System.out.println("Nama:" + nama );
        System.out.println("SKS: " + sks + "dengan IPK: " + ipk);
        System.out.println("Apakah Saya Lulus : " + islulus);

        int a = 10, b = 10, c = 5, d = 15;

        System.out.println("hasil perkalian 20 dan 10 : " + (a*b));
        System.out.println("hasil pembagian 5 dan 15 : " + ((double)c/d));

        System.out.println("modulus : " + (c%d) );

        Scanner input = new Scanner(System.in);
        System.out.print("Masukan Tanggal Lahir : ");
        int tanggalLahir = input.nextInt ();

        input.nextline();

        System.out.print("Masukan Nama : ");
        String namaLengkap = input.nextLine ();


        System.out.print(nama + " " + tanggalLahir);
        input.close();
    }
}

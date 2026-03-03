import java.util.Scanner; 

public class soalTugas1 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang ruangan : ");
        double panjang = input.nextDouble();
        
        System.out.print("Masukkan lebar ruangan : ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan tinggi ruangan : ");
        double tinggi = input.nextDouble();

        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);
        
        double literDibutuhkan = Math.ceil(luasDinding / 10);

        System.out.println("\n Hasil Perhitungan ---");
        System.out.println("Luas permukaan dinding ruangan: " + luasDinding + " m2"); // [cite: 89]
        System.out.println("Jumlah cat yang dibutuhkan    : " + (int)literDibutuhkan + " liter"); // [cite: 90]

        input.close(); 
    }
}
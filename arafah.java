import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   Simulasi Informasi Wukuf Arafah      ");
        System.out.println("========================================");

        System.out.print("Masukkan nama jamaah: ");
        String nama = input.nextLine();

        System.out.println("\nSelamat datang, " + nama + ".");
        System.out.println("Silakan pilih informasi yang ingin diketahui:");
        System.out.println("1. Pengertian Wukuf");
        System.out.println("2. Waktu Pelaksanaan");
        System.out.println("3. Amalan Sunnah");
        System.out.println("4. Keluar");
        
        boolean berjalan = true;
        while (berjalan) {
            System.out.print("\nPilih menu (1-4): ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    tampilkanPengertian();
                    break;
                case 2:
                    tampilkanWaktu();
                    break;
                case 3:
                    tampilkanAmalan();
                    break;
                case 4:
                    System.out.println("Semoga menjadi haji yang mabrur. Terima kasih.");
                    berjalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        input.close();
    }

    static void tampilkanPengertian() {
        System.out.println("[Info] Wukuf di Arafah adalah rukun haji yang paling utama.");
        System.out.println("Tanpa wukuf, ibadah haji seseorang tidak sah.");
    }

    static void tampilkanWaktu() {
        System.out.println("[Info] Dilaksanakan pada tanggal 9 Dzulhijjah.");
        System.out.println("Dimulai dari tergelincirnya matahari (waktu Dzuhur) hingga terbit fajar 10 Dzulhijjah.");
    }

    static void tampilkanAmalan() {
        System.out.println("[Info] Amalan yang dianjurkan:");
        System.out.println("- Memperbanyak doa dan dzikir.");
        System.out.println("- Membaca Talbiyah.");
        System.out.println("- Melakukan shalat jama' taqdim (Dzuhur dan Ashar).");
    }
}

import java.net.InetAddress;
import java.net.URL;
import java.util.Scanner;

public class DeteksiURL {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan URL atau IP: ");
            String alamat = input.nextLine();

            String ipAddress;

            // Jika input berupa URL
            if (alamat.startsWith("http://") || alamat.startsWith("https://")) {
                URL url = new URL(alamat);
                InetAddress inet = InetAddress.getByName(url.getHost());
                ipAddress = inet.getHostAddress();
            } else {
                // Jika langsung IP atau domain tanpa http
                InetAddress inet = InetAddress.getByName(alamat);
                ipAddress = inet.getHostAddress();
            }

            System.out.println("\nIP Address: " + ipAddress);

            String[] blok = ipAddress.split("\\.");
            int oktet1 = Integer.parseInt(blok[0]);

            String kelas = "";
            String netID = "";
            String hostID = "";

            // Menentukan kelas IP
            if (oktet1 >= 1 && oktet1 <= 126) {
                kelas = "A";
                netID = blok[0];
                hostID = blok[1] + "." + blok[2] + "." + blok[3];
            } else if (oktet1 >= 128 && oktet1 <= 191) {
                kelas = "B";
                netID = blok[0] + "." + blok[1];
                hostID = blok[2] + "." + blok[3];
            } else if (oktet1 >= 192 && oktet1 <= 223) {
                kelas = "C";
                netID = blok[0] + "." + blok[1] + "." + blok[2];
                hostID = blok[3];
            } else if (oktet1 >= 224 && oktet1 <= 239) {
                kelas = "D (Multicast)";
            } else if (oktet1 >= 240 && oktet1 <= 255) {
                kelas = "E (Experimental)";
            } else {
                kelas = "Tidak valid";
            }

            System.out.println("Kelas IP: " + kelas);
            if (kelas.equals("A") || kelas.equals("B") || kelas.equals("C")) {
                System.out.println("Net ID: " + netID);
                System.out.println("Host ID: " + hostID);
            }

            // Konversi ke biner
            System.out.println("\nKonversi Biner:");
            for (String b : blok) {
                int angka = Integer.parseInt(b);
                String biner = String.format("%8s", Integer.toBinaryString(angka)).replace(' ', '0');
                System.out.println(b + " = " + biner);
            }

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }

        input.close();
    }
}
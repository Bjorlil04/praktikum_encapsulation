import java.util.Scanner;

public class MainKinetic {
    // Property (encapsulation)
    private double massa;
    private double kecepatan;

    // Setter untuk massa
    public void setMassa(double massa) {
        this.massa = massa;
    }

    // Getter untuk massa
    public double getMassa() {
        return massa;
    }

    // Setter untuk kecepatan
    public void setKecepatan(double kecepatan) {
        this.kecepatan = kecepatan;
    }

    // Getter untuk kecepatan
    public double getKecepatan() {
        return kecepatan;
    }

    // Method untuk menghitung energi kinetik
    public double hitungEnergiKinetik() {
        return 0.5 * massa * kecepatan * kecepatan;
    }

    // Method utama
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MainKinetic kinetik = new MainKinetic();

        System.out.println("=== Program Hitung Energi Kinetik ===");

        // Input massa
        System.out.print("Masukkan massa benda (kg): ");
        double m = input.nextDouble();
        kinetik.setMassa(m);

        // Input kecepatan
        System.out.print("Masukkan kecepatan benda (m/s): ");
        double v = input.nextDouble();
        kinetik.setKecepatan(v);

        // Hitung energi kinetik
        double energi = kinetik.hitungEnergiKinetik();

        // Tampilkan hasil
        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Massa benda       : " + kinetik.getMassa() + " kg");
        System.out.println("Kecepatan benda   : " + kinetik.getKecepatan() + " m/s");
        System.out.println("Energi Kinetik    : " + energi + " joule");
    }
}
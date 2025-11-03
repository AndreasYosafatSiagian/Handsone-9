public class IntroToAbstractionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to Abstraction
         */

        // ===== TANPA ABSTRACTION: CARA BIASA =====
        System.out.println("=== TANPA ABSTRACTION ===");

        HewanBiasa hewan = new HewanBiasa("Hewan Umum");
        hewan.bersuara(); // Output: Hewan Umum bersuara...

        // ===== DENGAN ABSTRACTION: MENGGUNAKAN ABSTRACT CLASS =====
        System.out.println("\n=== DENGAN ABSTRACTION ===");

        // Buat object Kucing
        Kucing kucing = new Kucing("Kitty");
        kucing.bersuara();
        kucing.makan();
        kucing.tidur();

        // Buat object Anjing
        Anjing anjing = new Anjing("Bobby");
        anjing.bersuara();
        anjing.makan();
        anjing.tidur();

        // Buat object Burung
        Burung burung = new Burung("Tweety");
        burung.bersuara();
        burung.makan();
        burung.tidur();

        // ===== DEMONSTRASI ABSTRACTION =====
        System.out.println("\n=== DEMONSTRASI ABSTRACTION ===");

        Hewan[] hewanArray = new Hewan[3];
        hewanArray[0] = new Kucing("Kitty");
        hewanArray[1] = new Anjing("Bobby");
        hewanArray[2] = new Burung("Tweety");

        for (Hewan h : hewanArray) {
            h.bersuara();
        }

        // ===== KEUNTUNGAN ABSTRACTION =====
        System.out.println("\n=== KEUNTUNGAN ABSTRACTION ===");

        /*
         * 1. Menghindari pembuatan objek dari kelas yang terlalu umum.
         * 2. Memaksa subclass untuk mengimplementasikan perilaku spesifik.
         * 3. Kode menjadi lebih terstruktur dan mudah diperluas.
         * 4. Meningkatkan keterbacaan dan pemeliharaan kode.
         * 5. Mendukung konsep polymorphism.
         */
    }
}

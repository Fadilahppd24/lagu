import encapsulation.LaguEncap;
import inheritance.*;

public class LaguTest {
    public static void main(String[] args) {

        // === Encapsulation ===
        System.out.println("=== Encapsulation ===");
        LaguEncap encap = new LaguEncap();
        encap.setJudul("Hati-Hati di Jalan");
        encap.setPenyanyi("Tulus");
        encap.setDurasi(300);

        System.out.println("Judul: " + encap.getJudul());
        System.out.println("Penyanyi: " + encap.getPenyanyi());
        System.out.println("Durasi: " + encap.getDurasi() + " detik");

        // === Inheritance ===
        System.out.println("\n=== Inheritance ===");
        LaguPop pop = new LaguPop("Melompat Lebih Tinggi", "Sheila On 7");
        LaguDangdut dangdut = new LaguDangdut("Kopi Dangdut", "Fahmi Shahab");
        DangdutKoplo koplo = new DangdutKoplo("Oplosan", "Didi Kempot");
        LaguJazz jazz = new LaguJazz("Fly Me to The Moon", "Frank Sinatra");

        pop.putar();
        dangdut.putar();
        koplo.putar();
        jazz.putar();

        // === Multiple Inheritance via Interface ===
        System.out.println("\n=== Interface ===");
        System.out.println("Genre Pop: " + pop.genre());
        System.out.println("Artis Pop: " + pop.artis());
        pop.tambah();
        pop.hapus();
    }
}

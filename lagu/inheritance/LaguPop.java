package inheritance;

public class LaguPop extends Lagu implements Musik, Koleksi {

    public LaguPop(String judul, String penyanyi) {
        super(judul, penyanyi);
    }

    @Override
    public void putar() {
        System.out.println("Memutar lagu Pop: " + judul + " - " + penyanyi);
    }

    @Override
    public String genre() {
        return "Pop";
    }

    @Override
    public String artis() {
        return penyanyi;
    }

    @Override
    public void tambah() {
        System.out.println("Lagu Pop ditambahkan ke koleksi.");
    }

    @Override
    public void hapus() {
        System.out.println("Lagu Pop dihapus dari koleksi.");
    }
}

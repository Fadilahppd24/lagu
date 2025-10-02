package inheritance;

public class LaguDangdut extends Lagu {
    public LaguDangdut(String judul, String penyanyi) {
        super(judul, penyanyi);
    }

    @Override
    public void putar() {
        System.out.println("Memutar lagu Dangdut: " + judul + " - " + penyanyi);
    }
}

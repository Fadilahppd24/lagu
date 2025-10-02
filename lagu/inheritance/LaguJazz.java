package inheritance;

public class LaguJazz extends Lagu {
    public LaguJazz(String judul, String penyanyi) {
        super(judul, penyanyi);
    }

    @Override
    public void putar() {
        System.out.println("Memutar lagu Jazz: " + judul + " - " + penyanyi);
    }
}

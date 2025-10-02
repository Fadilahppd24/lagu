package inheritance;

public class Lagu {
    protected String judul;
    protected String penyanyi;

    public Lagu(String judul, String penyanyi) {
        this.judul = judul;
        this.penyanyi = penyanyi;
    }

    public void putar() {
        System.out.println("Memutar lagu: " + judul + " oleh " + penyanyi);
    }
}

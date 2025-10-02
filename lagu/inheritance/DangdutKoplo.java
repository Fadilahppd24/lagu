package inheritance;

public class DangdutKoplo extends LaguDangdut {
    public DangdutKoplo(String judul, String penyanyi) {
        super(judul, penyanyi);
    }

    @Override
    public void putar() {
        System.out.println("Memutar Dangdut Koplo: " + judul + " - " + penyanyi);
    }
}

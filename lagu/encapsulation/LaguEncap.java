package encapsulation;

public class LaguEncap {
    // atribut private (access modifier)
    private String judul;
    private String penyanyi;
    private int durasi; // dalam detik

    // setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenyanyi(String penyanyi) {
        this.penyanyi = penyanyi;
    }

    public void setDurasi(int durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        } else {
            this.durasi = 0;
        }
    }

    // getter
    public String getJudul() {
        return judul;
    }

    public String getPenyanyi() {
        return penyanyi;
    }

    public int getDurasi() {
        return durasi;
    }
}

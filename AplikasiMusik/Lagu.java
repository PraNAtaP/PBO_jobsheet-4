package AplikasiMusik;

public class Lagu {
    // deklarasi atribut lagu
    private String judul;   // judul lagu
    private String artis;   // nama artis/penyanyi
    private int durasi;     // durasi lagu dalam detik

    // Constructor, untuk inisialisasi objek Lagu baru
    public Lagu(String judul, String artis, int durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Method untuk menampilkan info lagu dalam bentuk String
    public String getInfoLagu() {
        return judul + " - " + artis + " (" + durasi + " detik)";
    }
}

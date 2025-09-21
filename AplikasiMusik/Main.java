package AplikasiMusik;

public class Main {
    public static void main(String[] args) {
        // Buat pengguna baru
        Pengguna user1 = new Pengguna("King");

        // Buat playlist
        user1.buatPlaylist("Favorit");
        user1.buatPlaylist("Lagu Santai");

        // Buat objek lagu
        Lagu lagu1 = new Lagu("Fix You", "Coldplay", 270);
        Lagu lagu2 = new Lagu("Hati-Hati di Jalan", "Tulus", 250);
        Lagu lagu3 = new Lagu("Someone Like You", "Adele", 300);

        // Buat playlist manual (sementara)
        Playlist favorit = new Playlist("Favorit");
        favorit.tambahLagu(lagu1);
        favorit.tambahLagu(lagu2);

        Playlist santai = new Playlist("Lagu Santai");
        santai.tambahLagu(lagu3);

        // Tampilkan isi playlist
        favorit.tampilkanDaftarLagu();
        santai.tampilkanDaftarLagu();
    }
}

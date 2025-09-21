package AplikasiMusik;

import java.util.ArrayList;

public class Playlist {
    // deklarasi atribut playlist
    private String namaPlaylist;        // nama playlist
    private ArrayList<Lagu> daftarLagu; // kumpulan lagu di playlist

    // Constructor, bikin playlist baru
    public Playlist(String namaPlaylist) {
        this.namaPlaylist = namaPlaylist;
        this.daftarLagu = new ArrayList<>();
    }

    // Tambah lagu ke playlist
    public void tambahLagu(Lagu lagu) {
        daftarLagu.add(lagu);
        System.out.println("Lagu ditambahkan: " + lagu.getInfoLagu());
    }

    // Hapus lagu dari playlist
    public void hapusLagu(Lagu lagu) {
        if (daftarLagu.remove(lagu)) {
            System.out.println("Lagu dihapus: " + lagu.getInfoLagu());
        } else {
            System.out.println("Lagu tidak ditemukan di playlist.");
        }
    }

    // Menampilkan semua lagu yang ada di playlist
    public void tampilkanDaftarLagu() {
        System.out.println("Playlist: " + namaPlaylist);
        if (daftarLagu.isEmpty()) {
            System.out.println("   (tidak ada lagu)");
        } else {
            for (Lagu lagu : daftarLagu) {
                System.out.println("   - " + lagu.getInfoLagu());
            }
        }
    }
}

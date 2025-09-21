package AplikasiMusik;

import java.util.ArrayList;

public class Pengguna {
    // deklarasi atribut user
    private String username;                      // nama user
    private ArrayList<Playlist> daftarPlaylist;   // kumpulan playlist milik user

    // Constructor, buat user baru
    public Pengguna(String username) {
        this.username = username;
        this.daftarPlaylist = new ArrayList<>();
    }

    // Buat playlist baru dan tambahkan ke daftar user
    public void buatPlaylist(String namaPlaylist) {
        Playlist playlistBaru = new Playlist(namaPlaylist);
        daftarPlaylist.add(playlistBaru);
        System.out.println("Playlist baru dibuat: " + namaPlaylist);
    }

    // Menampilkan semua playlist milik user
    public void lihatSemuaPlaylist() {
        System.out.println("Daftar playlist milik " + username + ":");
        if (daftarPlaylist.isEmpty()) {
            System.out.println("   (belum ada playlist)");
        } else {
            for (Playlist p : daftarPlaylist) {
                p.tampilkanDaftarLagu();
            }
        }
    }

    // Ambil playlist berdasarkan nama
    public Playlist getPlaylist(String namaPlaylist) {
        for (Playlist p : daftarPlaylist) {
            if (p != null && p.toString().equals(namaPlaylist)) {
                return p;
            }
        }
        return null;
    }
}

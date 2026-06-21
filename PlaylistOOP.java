/*
 * Nama Anggota Kelompok dan NIM:
 * 1. Klarin Kintany - 2902785173
 * 2. Dzaky Aprilliano - 2902783754
 * 3. Devia Nufitriana - 2902775784
 * 4. Aldi Wijaya Iskandar - 2502035253
 */

// Class Lagu untuk menyimpan satu data lagu saja (judul, artis, durasi)
// Semua atributnya private, jadi kalau mau akses bisa lewat getter/setter
class Lagu {
    private String judul;
    private String artis;
    private double durasi; // satuannya menit

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    public String getJudul() { return judul; }
    public String getArtis() { return artis; }
    public double getDurasi() { return durasi; }

    public void setJudul(String judul) { this.judul = judul; }
    public void setArtis(String artis) { this.artis = artis; }
    public void setDurasi(double durasi) { this.durasi = durasi; }

    // untuk menampilkan info 1 lagu, dipakai untuk cetak info lagu
    public void tampilkanInfo() {
        System.out.println("  Judul  : " + judul);
        System.out.println("  Artis  : " + artis);
        System.out.printf("  Durasi : %.2f menit%n", durasi);
        System.out.println();
    }
}


// Class User, ini parent untuk Admin sama Member
// yang berisi data dasar seperti nama & username
class User {
    private String nama;
    private String username;

    public User(String nama, String username) {
        this.nama = nama;
        this.username = username;
    }

    public String getNama() { return nama; }
    public String getUsername() { return username; }

    public void setNama(String nama) { this.nama = nama; }
    public void setUsername(String username) { this.username = username; }

    // method ini nanti di override oleh Admin & Member, beda-beda outputnya
    // (contoh polymorphism)
    public void tampilkanAkses() {
        System.out.println("[User] " + nama + " (@" + username + ") - Hak akses: Dasar");
    }
}


// Admin turunan dari User, jadi otomatis punya nama & username juga
// bedanya Admin bisa menambahkan lagu ke playlist
class Admin extends User {
    private Lagu[] playlist;
    private int jumlahLagu;
    private static final int KAPASITAS_MAX = 100;

    public Admin(String nama, String username) {
        super(nama, username); // panggil constructor User dulu
        playlist = new Lagu[KAPASITAS_MAX];
        jumlahLagu = 0;
    }

    // override punya User, karena hak akses Admin berbeda (full access)
    @Override
    public void tampilkanAkses() {
        System.out.println("[Admin] " + getNama() + " (@" + getUsername() +
                ") - Hak akses: FULL (tambah lagu, lihat playlist)");
    }

    // menambahkan lagu baru ke array playlist, cek dulu kapasitasnya masih ada atau tidak
    public void tambahLagu(Lagu lagu) {
        if (jumlahLagu < KAPASITAS_MAX) {
            playlist[jumlahLagu] = lagu;
            jumlahLagu++;
            System.out.println("  [+] Lagu \"" + lagu.getJudul() + "\" berhasil ditambahkan.");
        } else {
            System.out.println("  [!] Playlist penuh! Tidak dapat menambah lagu.");
        }
    }

    // looping semua lagu yang sudah ditambahkan, lalu dicetak satu-satu
    public void tampilkanPlaylist() {
        System.out.println("\n=== DAFTAR PLAYLIST (" + jumlahLagu + " lagu) ===");
        if (jumlahLagu == 0) {
            System.out.println("  Playlist masih kosong.");
            return;
        }
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.println("  [" + (i + 1) + "]");
            playlist[i].tampilkanInfo();
        }
    }

    // dipanggil dari Member untuk mengambil data playlist Admin
    public Lagu[] getPlaylist() { return playlist; }
    public int getJumlahLagu() { return jumlahLagu; }
}


// Member juga turunan dari User, tapi hak aksesnya lebih dibatasi
// cuma bisa liat & cari lagu, tidak bisa menambahkan
class Member extends User {

    public Member(String nama, String username) {
        super(nama, username);
    }

    // override lagi, kali ini buat versi Member (akses terbatas)
    @Override
    public void tampilkanAkses() {
        System.out.println("[Member] " + getNama() + " (@" + getUsername() +
                ") - Hak akses: TERBATAS (lihat & cari lagu)");
    }

    // member minta data playlist dari objek admin, lalu ditampilkan
    public void lihatDaftarLagu(Admin admin) {
        System.out.println("\n=== [" + getNama() + "] MELIHAT DAFTAR LAGU ===");
        Lagu[] playlist = admin.getPlaylist();
        int jumlahLagu = admin.getJumlahLagu();

        if (jumlahLagu == 0) {
            System.out.println("  Playlist masih kosong.");
            return;
        }
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.println("  [" + (i + 1) + "]");
            playlist[i].tampilkanInfo();
        }
    }

    // cari lagu berdasarkan judul, pakai linear search biasa (looping satu-satu)
    // huruf besar kecil dibuat sama, jadi "kangen" sama "KANGEN" dianggap sama
    public void cariLagu(Admin admin, String judulDicari) {
        System.out.println("\n=== HASIL PENCARIAN: \"" + judulDicari + "\" ===");
        Lagu[] playlist = admin.getPlaylist();
        int jumlahLagu = admin.getJumlahLagu();
        boolean ditemukan = false;

        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judulDicari)) {
                System.out.println("  Lagu ditemukan!");
                playlist[i].tampilkanInfo();
                ditemukan = true;
                break; // udah ketemu, tidak perlu lanjut looping lagi
            }
        }

        if (!ditemukan) {
            System.out.println("  Lagu \"" + judulDicari + "\" tidak ditemukan di playlist.");
        }
    }

    // hitung rata-rata durasi, dengan mentotal durasi semua lagu dibagi jumlah lagunya
    public void hitungRataRataDurasi(Admin admin) {
        int jumlahLagu = admin.getJumlahLagu();
        Lagu[] playlist = admin.getPlaylist();

        System.out.println("\n=== RATA-RATA DURASI PLAYLIST ===");
        if (jumlahLagu == 0) {
            System.out.println("  Playlist kosong, tidak bisa menghitung rata-rata.");
            return;
        }

        double total = 0;
        for (int i = 0; i < jumlahLagu; i++) {
            total += playlist[i].getDurasi();
        }
        double rata = total / jumlahLagu;
        System.out.printf("  Total Lagu    : %d lagu%n", jumlahLagu);
        System.out.printf("  Total Durasi  : %.2f menit%n", total);
        System.out.printf("  Rata-rata     : %.2f menit%n", rata);
    }
}


public class PlaylistOOP {

    public static void main(String[] args) {

        System.out.println("SISTEM MANAJEMEN PLAYLIST MUSIK");

        // buat objek admin dan member lebih dulu
        Admin admin = new Admin("Klarin Kintany", "klarin_admin");
        Member member = new Member("Dzaky Aprilliano", "dzaky_member");

        // contoh polymorphism, kita panggil tampilkanAkses() dari array User
        // padahal isinya beda objek (Admin & Member), outputnya juga beda
        System.out.println("\n--- INFORMASI PENGGUNA ---");
        User[] users = { admin, member };
        for (User u : users) {
            u.tampilkanAkses();
        }

        // admin menambahkan beberapa lagu ke playlist
        System.out.println("\n--- ADMIN MENAMBAHKAN LAGU ---");
        admin.tambahLagu(new Lagu("Cinta Luar Biasa", "Andmesh Kamaleng", 3.57));
        admin.tambahLagu(new Lagu("Senorita", "Shawn Mendes", 3.89));
        admin.tambahLagu(new Lagu("Kangen", "Dewa 19", 5.12));
        admin.tambahLagu(new Lagu("Runtuh", "Feby Putri", 4.30));
        admin.tambahLagu(new Lagu("Blinding Lights", "The Weeknd", 3.73));

        admin.tampilkanPlaylist();

        // sekarang dari sisi member, liat daftar lagu yang sudah ada
        member.lihatDaftarLagu(admin);

        // member mencoba mencari 2 lagu, satu ada satu enggak
        member.cariLagu(admin, "Kangen");
        member.cariLagu(admin, "Shape of You");

        member.hitungRataRataDurasi(admin);

        System.out.println();
        System.out.println("Program Selesai Dieksekusi");
    }
}
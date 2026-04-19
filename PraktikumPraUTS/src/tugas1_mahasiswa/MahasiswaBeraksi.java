public class MahasiswaBeraksi {
    public static void main(String[] args) {

        // Objek 1
        Mahasiswa mahasiswa1 = new Mahasiswa();
        mahasiswa1.nama = "Muhammad Rivan Surya";
        mahasiswa1.nim = "I.2510393";
        mahasiswa1.tampilkanNama();
        mahasiswa1.tampilkanNim();
        mahasiswa1.fps();

        // Objek 2
        Mahasiswa mahasiswa2 = new Mahasiswa();
        mahasiswa2.nama = "Alvaro Geraldi";
        mahasiswa2.nim = "I.2510279";
        mahasiswa2.tampilkanNama();
        mahasiswa2.tampilkanNim();
        mahasiswa2.olahraga();

        // Objek 3
        Mahasiswa mahasiswa3 = new Mahasiswa();
        mahasiswa3.nama = "Rizky Fikry Fadillah";
        mahasiswa3.nim = "I.2510408";
        mahasiswa3.tampilkanNama();
        mahasiswa3.tampilkanNim();
        mahasiswa3.game();
    }
}

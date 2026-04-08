public class mahasiswaNo25 {
    String nim, nama, kelas;
    double ipk;

    mahasiswaNo25() {
    }

    mahasiswaNo25(String nim, String nama, String kelas, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.ipk = ipk;
    }

    void tampil() {
        System.out.println(nim + " " + nama + " " + kelas + " " + ipk);
    }

    public void tampilInformasi() {
        System.out.println("NIM     : " + nim);
        System.out.println("Nama    : " + nama);
        System.out.println("Kelas   : " + kelas);
        System.out.println("IPK     : " + ipk);
    }
}
class DosenNo25 {
    String kode, nama;
    boolean jk;
    int usia;

    DosenNo25(String kode, String nama, boolean jk, int usia) {
        this.kode = kode;
        this.nama = nama;
        this.jk = jk;
        this.usia = usia;
    }

    void tampil() {
        System.out.println(kode + " " + nama + " " + usia);
    }
}
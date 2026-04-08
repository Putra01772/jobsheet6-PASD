public class mahasiswaDemoNo25 {
    public static void main(String[] args) {

        mahasiswaBerprestasiNo25 list = new mahasiswaBerprestasiNo25();

        // DATA SESUAI GAMBAR
        mahasiswaNo25 m1 = new mahasiswaNo25("111", "ayu", "2c", 3.7);
        mahasiswaNo25 m2 = new mahasiswaNo25("222", "dika", "2c", 3.0);
        mahasiswaNo25 m3 = new mahasiswaNo25("333", "ila", "2c", 3.8);
        mahasiswaNo25 m4 = new mahasiswaNo25("444", "susi", "2c", 3.1);
        mahasiswaNo25 m5 = new mahasiswaNo25("555", "yayuk", "2c", 3.4);

        // INPUT TAMPILAN
        System.out.println("Masukkan Data Mahasiswa ke-1");
        m1.tampil();
        System.out.println("Masukkan Data Mahasiswa ke-2");
        m2.tampil();
        System.out.println("Masukkan Data Mahasiswa ke-3");
        m3.tampil();
        System.out.println("Masukkan Data Mahasiswa ke-4");
        m4.tampil();
        System.out.println("Masukkan Data Mahasiswa ke-5");
        m5.tampil();

        // TAMBAH KE LIST
        list.tambah(m1);
        list.tambah(m2);
        list.tambah(m3);
        list.tambah(m4);
        list.tambah(m5);

        // SEBELUM SORT
        System.out.println("Data mahasiswa Sebelum sorting:");
        list.tampil();

        // SELECTION SORT
        System.out.println("Selection Sort (Ascending IPK):");
        list.selectionSort();
        list.tampil();

        // INSERTION SORT
        System.out.println("Data yang sudah terurut menggunakan INSERTION SORT (ASC):");
        list.insertionSort();
        list.tampil();

        // BUBBLE SORT DESC
        System.out.println("Data mahasiswa Setelah sorting berdasarkan IPK (DESC):");
        list.bubbleSort();
        list.tampil();
    }
}
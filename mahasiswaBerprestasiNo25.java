class mahasiswaBerprestasiNo25 {
    mahasiswaNo25[] list = new mahasiswaNo25[5];
    int idx;

    void tambah(mahasiswaNo25 m) {
        if (idx < list.length) {
            list[idx++] = m;
        }
    }

    void tampil() {
        System.out.printf("%-10s %-10s %-10s %-5s\n", "Nama", "NIM", "Kelas", "IPK");
        System.out.println("---------------------------------------------");
        for (mahasiswaNo25 m : list) {
            m.tampil();
        }
        System.out.println();
    }

    // Selection Sort (ASC)
    void selectionSort() {
        for (int i = 0; i < list.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < list.length; j++) {
                if (list[j].ipk < list[min].ipk) {
                    min = j;
                }
            }
            mahasiswaNo25 temp = list[min];
            list[min] = list[i];
            list[i] = temp;
        }
    }

    // Insertion Sort (ASC)
    void insertionSort() {
        for (int i = 1; i < list.length; i++) {
            mahasiswaNo25 temp = list[i];
            int j = i;
            while (j > 0 && list[j - 1].ipk > temp.ipk) {
                list[j] = list[j - 1];
                j--;
            }
            list[j] = temp;
        }
    }

    // Bubble Sort (DESC)
    void bubbleSort() {
        for (int i = 0; i < list.length - 1; i++) {
            for (int j = 1; j < list.length - i; j++) {
                if (list[j].ipk > list[j - 1].ipk) {
                    mahasiswaNo25 tmp = list[j];
                    list[j] = list[j - 1];
                    list[j - 1] = tmp;
                }
            }
        }
    }
}
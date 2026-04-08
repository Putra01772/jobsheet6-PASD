class DataDosenNo25 {
    DosenNo25 dataDosen[] = new DosenNo25[10];
    int idx;

    void tambah(DosenNo25 d) {
        dataDosen[idx++] = d;
    }

    void tampil() {
        for (DosenNo25 d : dataDosen) {
            if (d != null) d.tampil();
        }
    }

    void sortingASC() { // termuda ke tertua
        for (int i = 0; i < idx - 1; i++) {
            for (int j = 0; j < idx - i - 1; j++) {
                if (dataDosen[j].usia > dataDosen[j + 1].usia) {
                    DosenNo25 tmp = dataDosen[j];
                    dataDosen[j] = dataDosen[j + 1];
                    dataDosen[j + 1] = tmp;
                }
            }
        }
    }

    void sortingDSC() { // tertua ke muda
        for (int i = 0; i < idx - 1; i++) {
            int max = i;
            for (int j = i + 1; j < idx; j++) {
                if (dataDosen[j].usia > dataDosen[max].usia) {
                    max = j;
                }
            }
            DosenNo25 tmp = dataDosen[max];
            dataDosen[max] = dataDosen[i];
            dataDosen[i] = tmp;
        }
    }
}
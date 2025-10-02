class pegawai {
    public String nama;
    private String npwp;
    protected String matakuliah;

    pegawai(String paramnama, String paramNpwp, String paramMatakuliah) {
        nama = paramNama;
        npwp = paramNpwp;
        matakuliah = paramMatakuliah;
    }

    public void tampilData( {
        System.out.println("Nama          : " + nama);
        System.out.println("Npwp          : " + npwp);
        System.out.println("Mata Kuliah          : " + matakuliah);
    })

    private void mengajar() {
        System.out.println("Dosen" + nama + " sedang mengajar " + matakuliah);
    }

    protected void istirahat() {
        System.out.println("Dosen" + nama + " sedang istirahat ");
    }
}
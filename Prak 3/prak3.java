class Mahasiswa {
    String npm;
    String nama;
    String jurusan;
    double ipk;

    Mahasiswa(String paramNama, String paramJurusan, String paramNpm, String paramIpk) {
    nama = paramHNama;
    jurusan = paramJurusan;
    npm = paramNpm;
    ipk = paramIpk
    }
    
    void tampiData() {
        System.out.println("Nama    : " + nama   );
        System.out.println("Jurusan : " + jurusan);
        System.out.println("Npm     : " + Npm    );
        System.out.println("Ipk     : " + Ipk    );

    }
}
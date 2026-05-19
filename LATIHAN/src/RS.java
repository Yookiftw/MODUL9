public class RS {
    public String namaRS = "RS Sehat Selalu";
    public Ruangan[] ruang;
    public Dokter[] dokter;

    public RS(String namaRS, Dokter[] dokter){
    this.namaRS = namaRS;
    this.dokter = dokter;
    this.ruang = new Ruangan[]{
        new Ruangan("R-01", "2 Orang"),
        new Ruangan("R-02", "4 Orang")
    };
}

    public void cetaR(){
        for (Ruangan x : ruang){
            System.out.println(x.noRuang + " " + x.kapasitas);
        }
    }

    public void cetaD(){
        for (Dokter x : dokter){
            System.out.println(x.namaDokter + " " + x.spesialisasi);
        }
    }
}

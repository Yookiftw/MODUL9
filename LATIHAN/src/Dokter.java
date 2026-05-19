public class Dokter{
    public String namaDokter;
    public String spesialisasi;
    
    public Dokter(String namaDokter, String spesialisasi){
        this.namaDokter = namaDokter;
        this.spesialisasi = spesialisasi;
    }
    public void periksa(Pasien p){
        System.out.println("Dokter " + namaDokter + " memeriksa pasien " + p.namaPasien + ", umur " + p.umur + " tahun.");
    }
}
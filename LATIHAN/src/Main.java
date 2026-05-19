public class Main {
    public static void main(String[] args) throws Exception {
        Dokter d1 = new Dokter("Sanga", "Umum");
        Dokter d2 = new Dokter("Aji", "Anak");
        Pasien p1 = new Pasien("Bas", 28);
        Pasien p2 = new Pasien("Koro", 25);

        d1.periksa(p1);
        d2.periksa(p2);

        Dokter[] arrDokter = {d1, d2};
        RS rs = new RS("RS Sehat Selalu", arrDokter);
        rs.cetaR();
        rs.cetaD();

        rs = null;

        System.out.println(d1.namaDokter);
        System.out.println(p1.namaPasien);
        System.out.println(p2.namaPasien);
    }
}
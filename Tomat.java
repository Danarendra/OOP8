public class Tomat extends Sayuran {
    double ukuranBuah;

    public Tomat(String nama, String jenisTanah, int lamaTumbuh, double ukuranBuah) {
        super(nama, jenisTanah, lamaTumbuh);
        this.ukuranBuah = ukuranBuah;
    }

    @Override
    public void caraTumbuh() {
        System.out.println("Tomat tumbuh di tanah " + jenisTanah + " dengan buah berukuran sekitar " + ukuranBuah + " cm.");
    }
}

public class Bayam extends Sayuran {
    String warnaDaun;

    public Bayam(String nama, String jenisTanah, int lamaTumbuh, String warnaDaun) {
        super(nama, jenisTanah, lamaTumbuh);
        this.warnaDaun = warnaDaun;
    }

    @Override
    public void caraTumbuh() {
        System.out.println("Bayam tumbuh di tanah " + jenisTanah + " dengan daun berwarna " + warnaDaun + ".");
    }
}
public abstract class Sayuran {
    String nama;
    String jenisTanah;
    int lamaTumbuh;

    public Sayuran(String nama, String jenisTanah, int lamaTumbuh) {
        this.nama = nama;
        this.jenisTanah = jenisTanah;
        this.lamaTumbuh = lamaTumbuh;
    }

    public abstract void caraTumbuh();

    public void panen() {
        System.out.println(nama + " siap dipanen setelah " + lamaTumbuh + " hari.");
    }
}

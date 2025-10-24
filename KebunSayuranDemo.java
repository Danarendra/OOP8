public class KebunSayuranDemo {
    public static void main(String[] args) {
        Bayam bayam1 = new Bayam("Bayam Hijau", "gembur dan lembap", 25, "hijau tua");
        Tomat tomat1 = new Tomat("Tomat Cherry", "berhumus", 60, 3.5);

        bayam1.caraTumbuh();
        bayam1.panen();

        System.out.println();

        tomat1.caraTumbuh();
        tomat1.panen();
    }
}

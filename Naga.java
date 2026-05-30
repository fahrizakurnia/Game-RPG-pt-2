
public class Naga extends Musuh {

    public Naga() {
    super("Naga Api Hitam", 500);

    }
    // WAJIB ADA: dipaksa Java untuk meng-override

    @Override
    public void serangPemain() {
    System.out.println(this.namaMusuh + " menyemburkan nafas api dari udara! Player -50 HP");

    }
    @Override
    public void suaraKhas() {
        System.out.println("Suara: *ROOAAARRR!!!*");
    }

}
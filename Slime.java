public class Slime extends Musuh {

    public Slime() {

 // Memanggil constructor kelas induk abstrak

    super("Slime Asam", 50);
    }

 // WAJIB ADA: dipaksa Java untuk meng-override

    @Override

    public void serangPemain() {
    System.out.println(this.namaMusuh + " melompat dan menyiram cairan asam! Player -15 HP");

    }
    @Override
    public void suaraKhas() {
        System.out.println("Suara: *BLUB......BLUB.....BLUB!!!*");
    }

}
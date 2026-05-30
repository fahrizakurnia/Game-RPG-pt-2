
public class Zombie extends Musuh {


    public Zombie() {

        super("Zombie Merangkak", 150);
    }

    @Override

 public void serangPemain() {
    System.out.println(this.namaMusuh + " menerkam dan menggigit! Pemain kehilangan 20 HP.");

    }

@Override

public void suaraKhas() {
    System.out.println("Suara: *Groaaarr... brainsss...*");

    }

}
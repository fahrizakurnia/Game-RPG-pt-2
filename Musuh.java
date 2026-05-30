public abstract class Musuh {
    protected String namaMusuh;
    protected int healthPoint;

    // Constructor
    public Musuh(String nama, int hp) {
        this.namaMusuh = nama;
        this.healthPoint = hp;
    }
    // Concrete Method - tetap bisa diwariskan utuh

    public void terimaDamage(int damage) {
    this.healthPoint -= damage;
    System.out.println(this.namaMusuh + " terkena serangan! Sisa HP: " + this.healthPoint);

    }

    public abstract void serangPemain();
    public abstract void suaraKhas();

}
 

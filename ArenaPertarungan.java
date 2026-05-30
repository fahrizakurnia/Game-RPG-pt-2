import java.util.Scanner;

public class ArenaPertarungan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array monster
        Musuh[] gelombangMonster = new Musuh[4];

        gelombangMonster[0] = new Slime();
        gelombangMonster[1] = new Naga();
        gelombangMonster[2] = new Slime();
        gelombangMonster[3] = new Zombie();

        System.out.println("=====================================");
        System.out.println("      ARENA RPG: GELOMBANG MONSTER");
        System.out.println("=====================================\n");
        System.out.println("AWAS! Sekelompok monster menghadang Anda!");

        boolean isBermain = true;

        // Game Loop
        while (isBermain) {

            System.out.println("\n--- STATUS MONSTER ---");

            // Menampilkan daftar monster
            for (int i = 0; i < gelombangMonster.length; i++) {

                System.out.println(
                    (i + 1) + ". " +
                    gelombangMonster[i].namaMusuh +
                    " (HP: " + gelombangMonster[i].healthPoint + ")"
                );
            }

            System.out.println("5. Kabur dari pertarungan");

            System.out.print("\nPilih target (1-4) atau 5 untuk kabur: ");

            int pilihanTarget = input.nextInt();

            // Jika pemain memilih kabur
            if (pilihanTarget == 5) {

                System.out.println("Anda lari terbirit-birit...");
                isBermain = false;
                continue;
            }

            // Validasi pilihan
            if (pilihanTarget < 1 || pilihanTarget > 4) {

                System.out.println("Pilihan tidak valid!");

            } else {

                System.out.print("Masukkan kekuatan serangan (10-100): ");

                int power = input.nextInt();

                // Mengubah pilihan menjadi indeks array
                int idx = pilihanTarget - 1;

                // Menyerang monster
                gelombangMonster[idx].terimaDamage(power);
            }
        }

        input.close();
    }
}
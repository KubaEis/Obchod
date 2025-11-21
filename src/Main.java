import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws InterruptedException {
        Random rn = new Random();
        Obchod obchod = new Obchod();
        Thread odeber = new Thread(()->{
            for(int i=0;i<=5;i++){
                int random = rn.nextInt(1,10);
                obchod.nakup(random);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread pridej = new Thread(()->{
            for(int i=0;i<=5;i++){
                int random = rn.nextInt(5,15);
                obchod.dopln(random);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread uzivatel = new Thread(()->{
            System.out.println("Kolik chcete koupit polozek?");
            int pocetK = sc.nextInt();
            sc.nextLine();
            obchod.nakup(pocetK);
            System.out.println("Kolik chcete doplnit polozek?");
            int pocetD = sc.nextInt();
            sc.nextLine();
            obchod.dopln(pocetD);
        });
        pridej.start();
        odeber.start();
        uzivatel.start();

        pridej.join();
        odeber.join();
        uzivatel.join();

        System.out.println("Pocet polozek na sklade: "+ obchod.getPocetPolozek());



    }
}
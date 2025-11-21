public class Obchod {
    private int pocetPolozek = 50;
    Obchod(){}
    public synchronized void nakup(int pocet){
        if (pocet <= pocetPolozek){
            pocetPolozek -= pocet;
            System.out.println("Nakup polozek probehl.");
            System.out.println("Pocet polozek: " + pocetPolozek);
        }else{
            System.out.println("Nakup polozek neprobehl.");
            System.out.println("Neni dostatecny pocet polozek na sklade.");
            System.out.println("Pocet polozek: " + pocetPolozek);
        }
    }
    public synchronized void dopln(int pocet){
        if (pocet >= 1){
            pocetPolozek += pocet;
            System.out.println("Doplneni polozek probehlo.");
            System.out.println("Pocet polozek: " + pocetPolozek);
        }else{
            System.out.println("Doplneni polozek neprobehlo.");
            System.out.println("Nemuzete pridat mene nez 1 polozku.");
            System.out.println("Pocet polozek: " + pocetPolozek);
        }
    }
    public int getPocetPolozek() {
        return pocetPolozek;
    }



}

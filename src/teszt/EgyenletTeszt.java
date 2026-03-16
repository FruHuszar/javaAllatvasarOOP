package teszt;
import oop.Egyenlet;

public class EgyenletTeszt {
    
    public static void main(String[] args) {
        tesztesetek();
    }

    public static void tesztesetek() {
        tesztAmikorEgyenletHelyes();
        tesztArJoDbNem();
        tesztDbJoArNem();
        tesztAmikorVanNegatív();
        tesztMindenNulla();
    }

    private static void tesztAmikorEgyenletHelyes() {
        Egyenlet egyenlet = new Egyenlet(3.5, 0.5, 4.0/3.0, 100, 100);
        boolean eredmeny = egyenlet.vanMegoldas(5, 53, 42);
        
        if (!eredmeny) {
            System.err.println("HIBA: A helyes megoldást (5, 53, 42) nem fogadta el az Egyenlet!");
        } else {
            System.out.println("Sikeres teszt: Helyes megoldás (5, 53, 42) elfogadva.");
        }
    }

    private static void tesztArJoDbNem() {
        Egyenlet egyenlet = new Egyenlet(3.5, 0.5, 4.0/3.0, 100, 100);
        boolean eredmeny = egyenlet.vanMegoldas(0, 200, 0);
        
        if (eredmeny) {
            System.err.println("HIBA: Elfogadta a jó összeget rossz darabszámmal (200)!");
        } else {
            System.out.println("Sikeres teszt: Rossz darabszámot nem fogadta el.");
        }
    }

    private static void tesztDbJoArNem() {
        Egyenlet egyenlet = new Egyenlet(3.5, 0.5, 4.0/3.0, 100, 100);
        boolean eredmeny = egyenlet.vanMegoldas(100, 0, 0);
        
        if (eredmeny) {
            System.err.println("HIBA: Elfogadta a rossz összeget (350)!");
        } else {
            System.out.println("Sikeres teszt: Rossz összeget nem fogadta el.");
        }
    }

    private static void tesztAmikorVanNegatív() {
        Egyenlet egyenlet = new Egyenlet(3.5, 0.5, 4.0/3.0, 100, 100);
        boolean eredmeny = egyenlet.vanMegoldas(-10, 110, 0); 
        
        if (eredmeny) {
            System.out.println("HIBA: Az Egyenlet elfogad negatív darabszámot is.");
        } else {
            System.out.println("Sikeres teszt: Negatív számot nem fogadta el.");
        }
    }

    private static void tesztMindenNulla() {
        Egyenlet egyenlet = new Egyenlet(3.5, 0.5, 4.0/3.0, 100, 100);
        boolean eredmeny = egyenlet.vanMegoldas(0, 0, 0);
        
        if (eredmeny) {
            System.err.println("HIBA: képlet hibás, nullákat elfogadta!");
        } else {
            System.out.println("Sikeres teszt: Nulla darabszámokat nem fogadta el.");
        }
    }
}
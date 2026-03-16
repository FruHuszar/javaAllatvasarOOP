package teszt;

import oop.BruteForce;
import oop.Egyenlet;
import oop.Megoldas;

public class BruteforceTeszt {

    public static void main(String[] args) {
        tesztesetek();
    }

    public static void tesztesetek() {
        tesztAmikorHelyes(3.5, 0.5, 4.0/3, 100, 100, 5, 53, 42);
        tesztNemAdottVisszaSemmitAmikorHelytelen();
    }

    private static void tesztAmikorHelyes(double a, double b, double c, int ar, int db, int aDb, int bDb, int cDb) {
        Egyenlet e = new Egyenlet(a, b, c, ar, db);
        BruteForce bf = new BruteForce(e);
        bf.Megoldo();
        Megoldas[] lista = bf.getMegoldasokListaja();
        boolean megvan = false;
        
        for (Megoldas m : lista) {
            if (m != null && m.getsDb() == aDb && m.getkDb() == bDb && m.getjDb() == cDb) {
                megvan = true;
            }
        }

        if (!megvan) {
            System.err.println("HIBA: Nem találta meg a jó megoldást!");
        } else {
            System.out.println("Sikeres teszt: A jó megoldás szerepel a listában.");
        }
    }

    private static void tesztNemAdottVisszaSemmitAmikorHelytelen() {
        Egyenlet e = new Egyenlet(3.5, 0.5, 4.0/3.0, 1000, 100);
        BruteForce bf = new BruteForce(e);
        bf.Megoldo();
        
        Megoldas[] lista = bf.getMegoldasokListaja();
        boolean talaltValamit = false;
        for (Megoldas m : lista) {
            if (m != null) {
                talaltValamit = true;
            }
        }

        if (talaltValamit) {
            System.err.println("HIBA: Helytelen egyenlet értékeknél is talált megoldást!");
        } else {
            System.out.println("Sikeres teszt: Nem talált megoldást lehetetlne értékekre.");
        }
    }

}
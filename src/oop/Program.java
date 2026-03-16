package oop;
public class Program {
    public static void main(String[] args) {
        
        // Óra munka utáni otthoni javítások:
        // Nem működött a számítás jól a 4/3 miatt (Típuskonverzió)
        
        Egyenlet e = new Egyenlet(3.5, 0.5, 4.0/3, 100, 100);
        
        BruteForce bf = new BruteForce(e);

        bf.Megoldo();
        for (Megoldas megoldas : bf.getMegoldasokListaja()){
            int sDb = megoldas.getsDb();
            int kDb = megoldas.getkDb();
            int jDb = megoldas.getjDb();
            System.out.printf("Ennyi db sertés: %d | kecske: %d | juh:%d\n",sDb,kDb,jDb);
            
        }

        // teszt:
        // String visszateres = e.vanMegoldas(5, 53, 42) ? "van megoldás" : "nincs megoldás";
        // System.out.println("Ennyi db sertés: 5 | kecske: 53 | juh:42 " + visszateres);

    }
}

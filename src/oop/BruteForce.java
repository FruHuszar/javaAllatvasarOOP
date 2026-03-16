package oop;
public class BruteForce {
    private Egyenlet e;
    private Megoldas[] megoldasokListaja;
    
    public BruteForce(Egyenlet e){
        this.e = e;
        megoldasokListaja = new Megoldas[3];
    }
    
    public void Megoldo(){
        int db = 0;
        for (int sDb = 1; sDb < 28; sDb++) {
            for (int kDb = 1; kDb < 98-sDb; kDb++) {
                for (int jDb = 3; jDb < 72; jDb+=3) {
                    if (e.vanMegoldas(sDb, kDb, jDb)){
                        megoldasokListaja[db++] = new Megoldas(sDb, kDb, jDb);
                    }
                }
            }
        }
    }
    
    public Megoldas[] getMegoldasokListaja(){
        return megoldasokListaja;
    }
}

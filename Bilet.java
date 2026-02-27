package Bilete;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Clasa abstracta de baza - e "matrita" noastra
// Trebuie sa implementeze Cloneable ca sa putem folosi metoda clone()
abstract class Bilet implements Cloneable {
    protected String tipBilet;
    protected double pret;
    protected String codUnic;

    // Prototype Pattern
    //salut
    @Override
    public Bilet clone() {
        Bilet copie = null;
        try {
            // super.clone() face o copie bit-cu-bit a obiectului
            copie = (Bilet) super.clone();
            
            // Generam un cod random ca sa nu avem bilete cu acelasi ID
            // (Demonstram ca obiectele sunt independente dupa clonare)
            copie.codUnic = "TKT-" + (int)(Math.random() * 899999 + 100000);
        } catch (CloneNotSupportedException e) {
            System.out.println("Eroare la clonare!");
            e.printStackTrace();
        }
        return copie;
    }

    public double getPret() { return pret; }

    @Override
    public String toString() {
        // Am folosit String.format ca sa arate aliniat frumos in consola din interfata
        return String.format("[%s] Bilet %-10s | Pret: %.2f Lei", codUnic, tipBilet, pret);
    }
}

// Clasele pentru tipurile de bilete - mostenesc tot de la Bilet

class BiletStandard extends Bilet {
    public BiletStandard() {
        this.tipBilet = "Standard";
        this.pret = 150.0;
    }
}

class BiletVIP extends Bilet {
    public BiletVIP() {
        this.tipBilet = "VIP";
        this.pret = 500.0;
    }
}

// Clasa Registry - un fel de "depozit" de unde luam prototipurile

class BiletRegistry {
    // Map-ul unde tinem obiectele originale (cele pe care le clonam)
    private static Map<String, Bilet> prototipuri = new HashMap<>();
    
    // Lista in care tinem evidenta biletelor generate pentru profit
    private static List<Bilet> bileteVandute = new ArrayList<>();
    private static double profitTotal = 0;

    // Bloc static - se executa o singura data cand se incarca clasa
    static {
        // Punem in map cate un exemplar din fiecare
        prototipuri.put("Standard", new BiletStandard());
        prototipuri.put("VIP", new BiletVIP());
    }

    public static Bilet genereazaBilet(String tip) {
        // In loc sa facem "new", clonam prototipul din Map
        Bilet clona = prototipuri.get(tip).clone();
        
        // Salvam in lista si adunam pretul la profitul total
        bileteVandute.add(clona);
        profitTotal += clona.getPret();
        
        return clona;
    }

    // Metode de tip getter pentru interfata grafica
    public static double getProfitTotal() { return profitTotal; }
    public static int getNumarBilete() { return bileteVandute.size(); }
}
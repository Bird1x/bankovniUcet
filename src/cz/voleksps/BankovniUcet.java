package cz.voleksps;

public class BankovniUcet {
    private final String cisloUctu;
    private String jmenoMajitele;
    private double stavUctu;

    public BankovniUcet(String cisloUctu, String jmenoMajitele, double stavUctu) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavUctu = stavUctu;
    }
    public void vypisInfo(){
        System.out.println("Číslo ůčtu " + cisloUctu + " Jméno majitele " + jmenoMajitele + " Stav účtu " + stavUctu);

    }
}

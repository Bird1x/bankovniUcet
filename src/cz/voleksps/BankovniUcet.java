package cz.voleksps;

public class BankovniUcet {
    private final String cisloUctu;
    private String jmenoMajitele;
    private double stavUctu;

    public BankovniUcet(String cisloUctu, String jmenoMajitele) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavUctu = 0;
    }

    public String getCisloUctu() {
        return cisloUctu;
    }
    public boolean vyber(double castka){
        if (castka>0 && castka<stavUctu){
            stavUctu-=castka;
            return true;
        }else {
            return false;
        }
    }

    public double getStavUctu() {
        return stavUctu;
    }

    public void setStavUctu(double stavUctu) {
        this.stavUctu = stavUctu;
    }

    public boolean vloz(double castka){
        if (castka > 0){
            stavUctu += castka;
            return true;
        }else {
            return false;
        }

    }
    public void vypisInfo(){
        System.out.println("Číslo ůčtu " + cisloUctu + " Jméno majitele " + jmenoMajitele + " Stav účtu " + stavUctu);

    }
}

package cz.voleksps;

public class BankovniUcetZpoplatneny extends BankovniUcet {

    private double poplatekZaVyber;

    public BankovniUcetZpoplatneny(String cisloUctu, String jmenoMajitele, double poplatekZaVyber) {
        super(cisloUctu, jmenoMajitele);
        this.poplatekZaVyber = poplatekZaVyber;
    }
    @Override
    public void vypisInfo() {
        super.vypisInfo();
        System.out.println("Poplatek za výběr je: " + poplatekZaVyber);
        System.out.println("Číslo účtu: " + getCisloUctu());
    }

    @Override
    public boolean vyber(double castka) {
        if (castka>0 && getStavUctu()>=(castka+poplatekZaVyber)){
            setStavUctu(getStavUctu()-(castka+poplatekZaVyber));
        return true;
        }
        return false;
    }
}

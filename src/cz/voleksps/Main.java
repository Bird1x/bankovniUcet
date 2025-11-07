package cz.voleksps;

public class Main {
    public static void main(String[] args) {
        System.out.println("Projekt se třídou BankovniUcet v2");
        BankovniUcet bu01= new BankovniUcet("127-2566771/0100","Jan Novak");
        bu01.vypisInfo();
        BankovniUcetZpoplatneny buz01 = new BankovniUcetZpoplatneny("127-125888/100","Pavel Starý",50);
        bu01.vloz(100);
        buz01.vloz(200);
        bu01.vypisInfo();
        buz01.vyber(10);
        buz01.vypisInfo();

    }
}
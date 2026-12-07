package com.example.myapplication;

public class Kalkulator {
    public static int przeliczNaSystemDziesietny(String liczbaTekstowo, int system){
        int wynik =0;
        int potega =1;
        for (int i = liczbaTekstowo.length()-1; i >= 0 ; i--) {
            if ((int)liczbaTekstowo.charAt(i)>=(int)'A' && (int)liczbaTekstowo.charAt(i) <= 'F'){
                wynik = wynik + potega*((int)liczbaTekstowo.charAt(i)-(int)'A'+10);
            }else {
                wynik = wynik + potega * Integer.parseInt(liczbaTekstowo.charAt(i) + "");
            }
            potega = potega*system;
        }

        return wynik;
    }

    public static String przeliczZSystemuDziesietnego(int liczba, int system) {
        String wynik = "";

        while (liczba > 0) {
            int cyfra = liczba % system;

            if (cyfra > 9) {
                wynik = (char) (cyfra + 55) + wynik;
            } else {
                wynik = cyfra + wynik;
            }

            liczba = liczba / system;
        }

        return wynik;
    }
}

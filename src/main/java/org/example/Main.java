package org.example;

public class Main {

    public static void main(String[] args) {
        String wejscie = "1abc2\npqr3stu8vwx\na1b2c3d4e5f\ntreb7uchet";
        int suma = obliczSumeWartosciKalibracyjnych(wejscie);
        System.out.println("Suma wszystkich wartości kalibracyjnych wynosi: " + suma);
    }
    public static String[] podzielNaLinie(String wejscie) {
        return wejscie.split("\n");
    }
    public static int obliczWartoscKalibracyjna(String linia) {
        int pierwszaCyfra = 0;
        int ostatniaCyfra = 0;

        for (int i = 0; i < linia.length(); i++) {
            char c = linia.charAt(i);
            if (Character.isDigit(c)) {
                if (pierwszaCyfra == 0) {
                    pierwszaCyfra = Character.getNumericValue(c);
                }
                ostatniaCyfra = Character.getNumericValue(c);
            }
        }

        return pierwszaCyfra * 10 + ostatniaCyfra;
    }
    public static int obliczSumeWartosciKalibracyjnych(String wejscie) {
        String[] linie = podzielNaLinie(wejscie);
        int calkowitaSuma = 0;

        for (String linia : linie) {
            int wartoscKalibracyjna = obliczWartoscKalibracyjna(linia);
            calkowitaSuma += wartoscKalibracyjna;
        }
        return calkowitaSuma;
    }
}
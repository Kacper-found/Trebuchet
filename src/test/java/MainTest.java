import org.example.Main;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testObliczSumeWartosciKalibracyjnych() {
        String wejscie = "1abc2\npqr3stu8vwx\na1b2c3d4e5f\ntreb7uchet";
        int wynik = Main.obliczSumeWartosciKalibracyjnych(wejscie);
        assertEquals(142, wynik, "Suma wszystkich wartości kalibracyjnych powinna wynosić 142");
    }

    @Test
    public void testPodzielNaLinie() {
        String wejscie = "1abc2\npqr3stu8vwx\na1b2c3d4e5f\ntreb7uchet";
        String[] linie = Main.podzielNaLinie(wejscie);
        assertEquals(4, linie.length, "Wejście powinno zostać podzielone na 4 linie");
    }

    @Test
    public void testObliczWartoscKalibracyjna() {
        String linia = "1abc2";
        int wartoscKalibracyjna = Main.obliczWartoscKalibracyjna(linia);
        assertEquals(12, wartoscKalibracyjna, "Wartość kalibracyjna dla '1abc2' powinna wynosić 12");
    }

    @Test
    public void testObliczWartoscKalibracyjnaWithMultipleDigits() {
        String linia = "abc9xyz";
        int wartoscKalibracyjna = Main.obliczWartoscKalibracyjna(linia);
        assertEquals(99, wartoscKalibracyjna, "Wartość kalibracyjna dla 'abc9xyz' powinna wynosić 99");
    }

    @Test
    public void testObliczWartoscKalibracyjnaWithNoDigits() {
        String linia = "abcdef";
        int wartoscKalibracyjna = Main.obliczWartoscKalibracyjna(linia);
        assertEquals(0, wartoscKalibracyjna, "Dla linii bez cyfr, wartość kalibracyjna powinna wynosić 0");
    }
}


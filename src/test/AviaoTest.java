package test;

import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AviaoTest {
    @Test
    void deveAutorizarPouso() {

        TorreControle torre = new TorreControle();

        Aviao aviao = new Aviao("LATAM", torre);

        assertEquals("Torre autorizou pouso para LATAM", aviao.pousar());
    }
    @Test
    void naoDeveAutorizarPousoComAviaoPousando() {

        TorreControle torre = new TorreControle();

        Aviao aviao1 = new Aviao("GOL", torre);
        Aviao aviao2 = new Aviao("LATAM", torre);

        aviao1.pousar();
        assertEquals("Torre negou pouso para LATAM", aviao2.pousar());
    }
}

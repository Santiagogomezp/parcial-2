package pruebas;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeout;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import parcial_2.parcial;  

public class parcialtest {

    private parcial parcial;

    @BeforeEach
    public void setUp() {
        this.parcial = new parcial();
    }

    @Test
    public void raicesRealesDistintasTest() {
        double[] raices = parcial.calcularRaices(1, -3, 2); // x² - 3x + 2 = 0
        assertEquals(2.0, raices[0], 0.0001);
        assertEquals(1.0, raices[1], 0.0001);
    }

    @Test
    public void raicesIgualesTest() {
        double[] raices = parcial.calcularRaices(1, -2, 1); // (x - 1)^2 = 0
        assertEquals(1.0, raices[0], 0.0001);
        assertEquals(1.0, raices[1], 0.0001);
    }

    @Test
    public void coeficienteACeroLanzaExcepcionTest() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            parcial.calcularRaices(0, 2, 1);
        });
        assertEquals("El coeficiente 'a' no puede ser 0 (no es una ecuación cuadrática).", e.getMessage());
    }

    @Test
    public void discriminanteNegativoLanzaExcepcionTest() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            parcial.calcularRaices(1, 2, 5); // b^2 - 4ac = 4 - 20 = -16
        });
        assertEquals("El discriminante es negativo, las raíces serían complejas.", e.getMessage());
    }

    @Test
    public void rendimientoCalculoRaicesTest() {
        assertTimeout(Duration.ofMillis(50), () -> {
            parcial.calcularRaices(1, -3, 2);
        });
    }
}

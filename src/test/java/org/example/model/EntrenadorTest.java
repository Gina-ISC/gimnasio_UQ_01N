package org.example.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EntrenadorTest {

    @Test
    public void testAgregarClase() {
        Entrenador entrenador = new Entrenador("E1", "Carlos", "Lopez", "123", "carlos@uq.edu.co", "Spinning");

        Clase clase = new Clase(10, "08:00", "09:00", "SPIN1", entrenador);

        entrenador.agregarClase(clase);

        assertEquals(1, entrenador.getListClases().size());
        assertEquals(clase, entrenador.getListClases().get(0));
    }
}

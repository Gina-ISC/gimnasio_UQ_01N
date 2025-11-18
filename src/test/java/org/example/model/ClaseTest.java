package org.example.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClaseTest {
    @Test
    public void testAgregarAClase() {
        Entrenador e = new Entrenador("10","Pepe","Lopez","33","pepe@uq.edu.co","Cardio");
        Clase c = new Clase(1, "10:00","09:00","C1",e);
        Usuario u1 = new Usuario("1","Ana","Perez","123","ana@uq.edu.co",20,null,null,TipoUsuario.ESTUDIANTE);
        Usuario u2 = new Usuario("2","Luis","Gomez","555","luis@uq.edu.co",22,null,null,TipoUsuario.EXTERNO);

        assertTrue(c.agregarAClase(u1));
        assertFalse(c.agregarAClase(u2));
    }
}

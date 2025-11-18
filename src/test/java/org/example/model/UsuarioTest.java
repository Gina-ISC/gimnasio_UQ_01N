package org.example.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
    @Test
    public void testDescuentoEstudiante() {
        Usuario u = new Usuario("1", "Ana", "Perez", "123", "ana@uq.edu.co", 20, null, null, TipoUsuario.ESTUDIANTE);

        assertEquals(0.15, u.calcularDescuento(), 0.0001);
    }
}

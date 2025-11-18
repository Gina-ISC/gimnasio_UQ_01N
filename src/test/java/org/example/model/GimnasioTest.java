package org.example.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GimnasioTest {
    @Test
    public void testBuscarPersonaExistente() {
        Gimnasio g = new Gimnasio("123","Gym UQ","Cra X","12345","gym@uq.edu.co");
        Usuario u = new Usuario("1","Ana","Perez","123", "ana@uq.edu.co",20, null,null, TipoUsuario.ESTUDIANTE);

        g.registrarPersona(u);
        Persona encontrada = g.buscarPersona("1");

        assertNotNull(encontrada);
        assertEquals("Ana", encontrada.getNombre());
    }
}

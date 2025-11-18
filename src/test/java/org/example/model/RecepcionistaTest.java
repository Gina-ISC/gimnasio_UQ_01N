package org.example.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecepcionistaTest {

    @Test
    public void testRegistrarPersona() {
        Gimnasio g = new Gimnasio("1","Gym UQ","Calle X","111","gym@uq.com");
        Recepcionista r = new Recepcionista("99","Laura","Castro", "555","laura@uq.com", g);
        Usuario u = new Usuario("7","Juan","Solano","666","j@uq.com",25,null,null,TipoUsuario.EXTERNO);

        r.registrarPersona(u);

        assertEquals(1, g.getListPersonas().size());
        assertEquals("Juan", g.getListPersonas().get(0).getNombre());
    }
}

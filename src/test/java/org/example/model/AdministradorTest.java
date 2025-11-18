package org.example.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdministradorTest {
    @Test
    public void testCrearClase() {
        Gimnasio g = new Gimnasio("1","Gym UQ","Calle X","111","gym@uq.com");
        Administrador admin = new Administrador("10","Carlos","Admin", "555","admin@uq.com", g);
        Entrenador e = new Entrenador("20","Pedro","Lopez","333","p@uq.com","Pesas");
        Clase c = new Clase(20,"11:00","10:00","Z1",e);

        admin.crearClase(c);

        assertEquals(1, g.getListClases().size());
        assertEquals(e, g.getListClases().get(0).getTheEntrenador());
    }
}

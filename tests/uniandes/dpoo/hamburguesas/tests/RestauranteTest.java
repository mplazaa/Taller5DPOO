package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;

public class RestauranteTest {
    
    private Restaurante restaurante;
    
    @BeforeEach
    void setUp() throws Exception {
        restaurante = new Restaurante();
    }
    
    @Test
    void testPuedoCrearUnPedido() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Pepito", "Calle 22 # 12-34");
        assertNotNull(restaurante.getPedidoEnCurso());
        assertEquals("Pepito", restaurante.getPedidoEnCurso().getNombreCliente());
        assertEquals("Calle 22 # 12-34", restaurante.getPedidoEnCurso().getDireccionCliente());
    }
    
    @Test
    void testAlCrearRestauranteNoHayPedidoEnCurso() {
        assertNull(restaurante.getPedidoEnCurso());
    }
    
    @Test
    void testAlCrearRestauranteListasEstanVacias() {
        assertTrue(restaurante.getPedidos().isEmpty(), "Lista de pedidos debe estar vacía");
        assertTrue(restaurante.getMenuBase().isEmpty(), "Menú base debe estar vacío");
        assertTrue(restaurante.getMenuCombos().isEmpty(), "Menú de combos debe estar vacío");
        assertTrue(restaurante.getIngredientes().isEmpty(), "Lista de ingredientes debe estar vacía");
    }
}
    
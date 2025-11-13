package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Combo;
import java.util.ArrayList;

public class PedidoTest {
	private Pedido pedido;
	private ProductoMenu hamburguesa;
	private ProductoMenu papas;
	
	@BeforeEach
	void setUp()throws Exception{
		pedido= new Pedido("Pepito", "Calle 22 # 12-34");
		hamburguesa = new ProductoMenu("Hamburguesa Especial", 15000);
		papas= new ProductoMenu("Papas Medianas", 5000);
	}
	
	@Test
	void testGetIdPedido() {
		assertTrue(pedido.getIdPedido()>=0);
	}
	
	@Test
	void testGetNombreCliente() {
		assertEquals("Pepito", pedido.getNombreCliente());
	}
	
	@Test
	void testAgregarProducto() {
		assertEquals(0, pedido.getPrecioNetoPedido());
	    pedido.agregarProducto(hamburguesa);
	    assertEquals(15000, pedido.getPrecioNetoPedido());
	    pedido.agregarProducto(papas);
	    assertEquals(20000, pedido.getPrecioNetoPedido()); // 15000 + 5000
	}
	
	@Test
    void testGetPrecioNetoPedidoVacio() {
        assertEquals(0, pedido.getPrecioNetoPedido());
    }
    
    @Test
    void testGetPrecioNetoPedidoConProductosNormales() {
        pedido.agregarProducto(hamburguesa);
        pedido.agregarProducto(papas);
        assertEquals(20000, pedido.getPrecioNetoPedido()); 
    }
    
    @Test
    void testGetPrecioNetoPedidoConCombo() {
        ArrayList<ProductoMenu> itemsCombo = new ArrayList<>();
        itemsCombo.add(hamburguesa);
        itemsCombo.add(papas);
        Combo combo = new Combo("Combo Test", 0.10, itemsCombo);
        pedido.agregarProducto(combo);
        int precioNeto = pedido.getPrecioNetoPedido();
        assertEquals(combo.getPrecio(), precioNeto);
    }
    
    @Test
    void testGetPrecioIVAPedido() {
        pedido.agregarProducto(hamburguesa);
        int precioNeto = pedido.getPrecioNetoPedido();
        int ivaEsperado = (int) (precioNeto * 0.19);
        assertEquals(ivaEsperado, pedido.getPrecioIVAPedido());
    }
    
    @Test
    void testGetPrecioTotalPedido() {
        pedido.agregarProducto(hamburguesa);
        int totalEsperado = pedido.getPrecioNetoPedido() + pedido.getPrecioIVAPedido();
        
        assertEquals(totalEsperado, pedido.getPrecioTotalPedido());
    }
    
    @Test
    void testGenerarTextoFacturaConPedidoVacio() {
        String factura = pedido.generarTextoFactura();
        
        assertTrue(factura.contains("Juan Pérez"));
        assertTrue(factura.contains("Calle 123 #45-67"));
        assertTrue(factura.contains("Precio Neto:  0"));
        assertTrue(factura.contains("IVA:          0"));
        assertTrue(factura.contains("Precio Total: 0"));
    }
    
    @Test
    void testGenerarTextoFacturaConProductos() {
        pedido.agregarProducto(hamburguesa);
        String factura = pedido.generarTextoFactura();
        
        assertTrue(factura.contains("Hamburguesa Especial"));
        assertTrue(factura.contains("15000"));
    }

    
	}
}

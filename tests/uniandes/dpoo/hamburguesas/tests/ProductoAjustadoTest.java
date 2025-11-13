package uniandes.dpoo.hamburguesas.tests;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado; 
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;

public class ProductoAjustadoTest {

	private ProductoMenu pBase;
	private ProductoAjustado pAjustado;
	
	@BeforeEach
	void setUp() throws Exception {
		pBase= new ProductoMenu("Hamburguesa Clásica", 10000);
		pAjustado= new ProductoAjustado(pBase);
	}
	
	@Test
	void testGetNombre() {
		assertEquals("Hamburguesa Clásica", pAjustado.getNombre());
	}
	
	@Test
	void testGetPrecio() {
		assertEquals(0, pAjustado.getPrecio());
	}
	
	@Test
	void testGenerarTextoFactura() {
		String factura=pAjustado.generarTextoFactura();
		assertTrue(factura.contains("Hamburguesa Clásica"));
		assertTrue(factura.contains("0"));
	}
	
	@Test
	void testGetPrecioSinModificaciones() {
		assertNotNull(pAjustado);
	}
	
}

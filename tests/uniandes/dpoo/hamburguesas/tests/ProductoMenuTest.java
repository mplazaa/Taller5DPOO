package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	private ProductoMenu p;
	
	@BeforeEach
	void setUp() throws Exception{
		p= new ProductoMenu("Hamburguesa Especial", 15000);
	}
	
	@Test
	void testGetNombre() {
		assertEquals("Hamburguesa Especial", p.getNombre());
	}
	
	@Test
	void testGetPrecio() {
		assertEquals(15000, p.getPrecio());
	}
	
	@Test
	void testGenerarTextoFactura() {
		String factura=p.generarTextoFactura();
		assertTrue(factura.contains("Hamburguesa Especial"));
		assertTrue(factura.contains("15000"));
	}
	
	@Test 
	void testConstructorConPrecioCero() {
		ProductoMenu p0=new ProductoMenu("Producto Gratis", 0);
		assertEquals(0, p0.getPrecio());
		assertEquals("Producto Gratis", p0.getNombre());
	}
}

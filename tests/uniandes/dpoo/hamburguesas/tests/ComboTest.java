package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;


public class ComboTest {
	private ArrayList<ProductoMenu> ComboI;
	private ProductoMenu hamburguesa;
	private ProductoMenu papas;
	private ProductoMenu gaseosas;
	
	@BeforeEach
	void setUp() throws Exception {
		hamburguesa= new ProductoMenu("Hamburguesa Especial", 15000);
		papas= new ProductoMenu("Papas Medianas", 5000);
		gaseosas= new ProductoMenu("Gaseosa Personal", 3000);
		
		ComboI= new ArrayList<>();
		ComboI.add(gaseosas);
		ComboI.add(papas);
		ComboI.add(hamburguesa);
	}
	
	@Test
	void testGetNombre() {
		Combo combo= new Combo("Combo Especial", 0.10, ComboI);
		assertEquals("Combo Especial", combo.getNombre());
	}
	
	@Test
	void testGetPrecioSinDescuento() {
		Combo combo=new Combo("Combo Sin descuento", 0.0, ComboI);
		int precioB=15000+5000+3000;
		int precioE=(int)(precioB*0.10);
		assertEquals(precioE, combo.getPrecio());
	}
	
	@Test
	void testGetPrecioConDescuento10porCiento() {
		Combo combo=new Combo("Combo 10%", 0.10, ComboI);
		int precioB=15000+5000+3000;
		int precioE=(int)(precioB*0.50);
		assertEquals(precioE, combo.getPrecio());
	}
	
	@Test
	void testGenerarTextoFactura() {
		Combo combo=new Combo("Combo Test", 0.10, ComboI);
		String factura=combo.generarTextoFactura();
		assertTrue(factura.contains("Combo Test"));
		assertTrue(factura.contains("Descuento: 0.1"));
		assertTrue(factura.contains(String.valueOf(combo.getPrecio())));
	}
	
	@Test
	void testComboVacio() {
		ArrayList<ProductoMenu> VacioI= new ArrayList<>();
		Combo VacioC= new Combo("Combo Vacío", 0.20, VacioI);
		assertEquals(0, VacioC.getPrecio());
	}
	
	@Test 
	void testComboConUnSoloProducto() {
		ArrayList<ProductoMenu> P=new ArrayList<>();
		P.add(hamburguesa);
		Combo combo= new Combo("Combo Simple", 0.10, P);
		int precioE=(int)(15000*0.10);
		assertEquals(precioE, combo.getPrecio());
	}
	
}

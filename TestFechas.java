import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestFechas {
	//Para implementar posteriormente
	@Test
	void testFecha() {
		fail("Not yet implemented");
	}

	//validación de que la fecha introducida es correcta
	@Test
	void testValida() {		
		Fecha fech=new Fecha(32,10,2026);
		assertEquals(true, fech.valida(), "Fecha incorrecta");
	}

}


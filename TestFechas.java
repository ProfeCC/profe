import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestFechas {

	@Test
	void testFecha() {
		fail("Not yet implemented");
	}

	@Test
	void testValida() {
		
		Fecha fech=new Fecha(32,10,2026);
		assertEquals(true, fech.valida(), "Fecha incorrecta");
	}

}

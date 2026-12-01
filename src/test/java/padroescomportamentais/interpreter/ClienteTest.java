package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Cliente cliente = new Cliente();
        cliente.setPeso(100.0);
        cliente.setAltura(2.0);

        assertEquals(25.0, cliente.calcularImc());
    }

}
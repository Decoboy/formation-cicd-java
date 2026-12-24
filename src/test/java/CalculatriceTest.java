import fr.formation.Calculatrice;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatriceTest {

    @Test
    void testAddition() {
        Calculatrice calculatrice = new Calculatrice();
        Assertions.assertEquals(5, calculatrice.additionner(2, 3));
    }

    @Test
    void testMultiplication() {
        Calculatrice calculatrice = new Calculatrice();
        Assertions.assertEquals(12, calculatrice.multiplier(3, 4));
    }
}
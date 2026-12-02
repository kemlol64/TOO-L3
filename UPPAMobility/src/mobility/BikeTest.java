package mobility;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BikeTest {
    @Test 
    void unVeloClassiqueDisponibleReturnsTrue () {
        Bike velo = new Bike("V001");
        assertTrue(velo.canBeRented());
    }
}

package mobility;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ElectricBikeTest {
@Test
void batteryAtThresholdAllowsRental() {
Bike bike = new ElectricBike("EB-201", 10);
assertTrue(bike.canBeRented());
}

@Test
void invalideBatterieValueInConstructor(){
    assertThrows(IllegalArgumentException.class,() -> new ElectricBike("EB-NEG", -1));
    assertThrows(IllegalArgumentException.class,() -> new ElectricBike("EB-NEG", 150));
}

@Test 
void batteryAtFiveCannotBeRented(){
    Bike fivePercentBike= new ElectricBike("EB-005", 5);
    assertFalse(fivePercentBike.canBeRented());
}
@Test 
void batteryAtTenCannotBeRented(){
    Bike tenPercentBike= new ElectricBike("EB-010",10);
    assertTrue(tenPercentBike.canBeRented());
}
@Test 
void batteryAtFiftyCannotBeRented(){
    Bike fiftyPercentBike= new ElectricBike("EB-050", 50);
    assertTrue(fiftyPercentBike.canBeRented());
}

}
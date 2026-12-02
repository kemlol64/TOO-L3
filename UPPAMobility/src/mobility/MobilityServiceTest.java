package mobility;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;

public class MobilityServiceTest {
    User Alice;
    Station campusNord;
    Bike bike104;
    Bike bike105;
    Bike bike106;
    MobilityService service;
    @BeforeEach 
    void SetUp(){
        Alice = new User("User-001","Alice");
        campusNord = new Station("Campus-Nord", 5);
        bike104 = new Bike("B-104");
        bike105 = new Bike("B-105");
        bike106 = new Bike("B-106");
        service = new MobilityService();
        campusNord.addBike(bike104);
        campusNord.addBike(bike105);
        campusNord.addBike(bike106);
    }

    @Test 
    void OtherBikesStatusNotChangedAfterRent (){
        assertTrue(campusNord.containsBike(bike105) && campusNord.containsBike(bike106));

        service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());

        assertTrue(campusNord.containsBike(bike105) && campusNord.containsBike(bike106));
    }

        @Test 
    void BikeInStationBeforeRentNotAfter (){
        assertTrue(campusNord.containsBike(bike104));

        service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());

        assertFalse(campusNord.containsBike(bike104));
    }

        @Test 
    void BikeCanBeRentedBeforeRentNotAfter (){
        assertTrue(bike104.canBeRented());

        service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());

        assertFalse(bike104.canBeRented());
    }

    @Test 
    void ActiveRentalCreated () {
        Rental location=service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());
        assertTrue(location.getUser()==Alice);
        assertTrue(location.getBike()==bike104);
        assertTrue(location.isActive());
    }

}

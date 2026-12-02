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
    Station Bibliotheque;
    Bike bike104;
    Bike bike105;
    Bike bike106;
    Bike ElecBike50;
    MobilityService service;

    @BeforeEach 
    void SetUp(){
        Alice = new User("User-001","Alice");
        campusNord = new Station("Campus-Nord", 5);
        Bibliotheque =new Station("Bibliotheque", 3);
        bike104 = new Bike("B-104");
        bike105 = new Bike("B-105");
        bike106 = new Bike("B-106");
        ElecBike50 = new ElectricBike("EB-050", 50);
        service = new MobilityService();
        campusNord.addBike(bike104);
        campusNord.addBike(bike105);
        campusNord.addBike(bike106);
        campusNord.addBike(ElecBike50);
    }

    //TEST SUR LA PARTIE EMPREINT D'UN VELO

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

    @Test 
    void ElectricBikeRentSucced(){
        Rental ElectricLocation=service.rentBike(Alice,ElecBike50,campusNord,LocalDateTime.now());
        assertFalse(campusNord.containsBike(ElecBike50));
        assertFalse(ElecBike50.canBeRented());
        assertTrue(ElectricLocation.getUser()==Alice);
        assertTrue(ElectricLocation.getBike()==ElecBike50);
        assertTrue(ElectricLocation.isActive());
    }

    // TEST SUR LA PARTIE RESTITUTION D'UN VELO

    @Test 
    void locationTermineApresLeReturn(){
        Rental location=service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());
        service.returnBike(location, Bibliotheque, LocalDateTime.now());
        assertFalse(location.isActive());
    }

    @Test 
    void LaDateDeReturnBikeEqualsLaDateFournie(){
        Rental location=service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());
        service.returnBike(location, Bibliotheque, LocalDateTime.of(2026, 12, 25, 14, 30, 0));
        assertEquals(location.getReturnTime(),LocalDateTime.of(2026, 12, 25, 14, 30, 0));
    }

    @Test 
    void BikeEstPresentDansLaStationArrive(){
        Rental location=service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());
        service.returnBike(location, Bibliotheque, LocalDateTime.of(2026, 12, 25, 14, 30, 0));
        assertTrue(Bibliotheque.containsBike(bike104));
    }

    @Test 
    void BikeIsAvailableAgainAfterReturnBike(){
        Rental location=service.rentBike(Alice,bike104,campusNord,LocalDateTime.now());
        service.returnBike(location, Bibliotheque, LocalDateTime.of(2026, 12, 25, 14, 30, 0));
        assertTrue(bike104.canBeRented());
    }






}

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import mobility.Bike;
import mobility.ElectricBike;
import mobility.MobilityService;
import mobility.Rental;
import mobility.Station;
import mobility.User;

public class Main {

    public static void main(String[] args) {
        Station campusNord = new Station("Campus Nord", 5);
        Station bibliotheque = new Station("Bibliotheque", 5);
        Station station2 = new Station("Campus sud", 5);

        User alice = new User("U-1", "Alice");
        User messi = new User("U-10", "messi");

        Bike b104 = new Bike("B-104");
        Bike b105 = new Bike("B-105");
        Bike b106 = new Bike("B-106");

        Bike b1 = new Bike ("B -110 ") ;
        Bike b2 = new ElectricBike ("EB -201 ", 50) ;
        Bike b3 = new ElectricBike ("EB -202 ", 5) ;
        Bike b4 = new ElectricBike ("EB -204 ", 10) ;


        System.out.println("le velo "+ b1 +" est emprintable :"+ b1.canBeRented());
        List<Bike> bikes =new ArrayList<>();
        bikes.add(b1);
        bikes.add(b2);
        bikes.add(b3);

        //station2.addBike(b106);
        bibliotheque.addBike(b104);
        bibliotheque.addBike(b2);
        bibliotheque.addBike(b4);
        bibliotheque.addBike(b3);

        MobilityService service = new MobilityService();
        Rental rental = service.rentBike(messi, b2, bibliotheque, LocalDateTime.now());
        service.returnBike(rental, station2, LocalDateTime.now());

        Rental rentalbatterie10 = service.rentBike(messi, b4, bibliotheque, LocalDateTime.now());
        service.returnBike(rentalbatterie10, station2, LocalDateTime.now());

        
        Rental rentalbatterie5 = service.rentBike(messi, b3, bibliotheque, LocalDateTime.now());
        service.returnBike(rentalbatterie5, station2, LocalDateTime.now());

        
    } 
}
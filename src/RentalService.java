public class RentalService {

    public static final double BASE_FARE = 3.0;

    public void simulateApplicationInput(RegisteredUsers user) {
        System.out.println("\n--- Rental Service Started ---");
        user.displayUserType();

        removeTrip(user);
    }

    public void removeTrip(RegisteredUsers user) {
        double finalFare = user.calculateFare(BASE_FARE);
        System.out.println("Base Fare: " + BASE_FARE);
        System.out.println("Final Fare for User: " + finalFare);
        System.out.println("Trip ended. Fare calculated.\n");
    }
}
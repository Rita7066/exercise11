public class AdminPanel {

    public static void main(String[] args) {
        UserService userService = new UserService();
        RentalService rentalService = new RentalService();

        RegisteredUsers regularUser = userService.addNewUser(
                "Regular",
                "John Doe",
                "john@example.com"
        );

        RegisteredUsers vipUser = userService.addNewUser(
                "VIP",
                "Jane Smith",
                "jane@example.com"
        );

        rentalService.simulateApplicationInput(regularUser);
        rentalService.simulateApplicationInput(vipUser);
    }
}
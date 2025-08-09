public class Main {

    public static void main(String[] args) {
        User user = new User.UserBuilder("Mahmoud", "Adel")
                .age(24)
                .email("mahmoud@gmail.com")
                .build();

        System.out.println(user);
    }

}
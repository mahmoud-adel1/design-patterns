public class User {
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String phone;
    private String address;
    private Gender gender;

    private User(UserBuilder userBuilder) {
        this.firstName = userBuilder.firstName;
        this.lastName = userBuilder.lastName;
        this.age = userBuilder.age;
        this.email = userBuilder.email;
        this.phone = userBuilder.phone;
        this.address = userBuilder.address;
        this.gender = userBuilder.gender;
    }

    @Override
    public String toString() {
        return "User{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", gender=" + gender +
                '}';
    }

    public static class UserBuilder {
        private String firstName;
        private String lastName;
        private int age;
        private String email;
        private String phone;
        private String address;
        private Gender gender;

        public UserBuilder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public void setGender(Gender gender) {
            this.gender = gender;
        }

        public UserBuilder age(int age) {
            setAge(age);
            return this;
        }

        public UserBuilder email(String email) {
            setEmail(email);
            return this;
        }

        public UserBuilder phone(String phone) {
            setPhone(phone);
            return this;
        }

        public UserBuilder address(String address) {
            setAddress(address);
            return this;
        }

        public UserBuilder gender(Gender gender) {
            setGender(gender);
            return this;
        }

        public User build() {
            User user = new User(this);
            return user;
        }

    }

}

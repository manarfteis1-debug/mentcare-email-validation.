public class EmailValidator {

    public boolean isValidEmail(String email) {

        if (email == null || email.isEmpty()) {
            return false;
        }

        String emailPattern = "^[A-Za-z0-9._-]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}$";

        return email.matches(emailPattern);
    }
}

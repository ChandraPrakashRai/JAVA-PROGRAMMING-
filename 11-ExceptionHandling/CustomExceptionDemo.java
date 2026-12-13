public class CustomExceptionDemo {
    private static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) {
            super(message);
        }
    }

    private static void register(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Registration requires an age of at least 18.");
        }
        System.out.println("Registration completed.");
    }

    public static void main(String[] args) {
        int[] agesToTry = {16, 21};
        for (int age : agesToTry) {
            try {
                System.out.println("Trying age: " + age);
                register(age);
            } catch (InvalidAgeException exception) {
                System.out.println("Registration failed: " + exception.getMessage());
            }
        }
    }
}

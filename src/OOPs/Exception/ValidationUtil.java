package OOPs.Exception;

public class ValidationUtil {
    public static void main(String[] args) {
        LoginRequest loginRequest = new LoginRequest(null,"Aulia");
        try {
            validate(loginRequest);
        } catch (ValidationException | NullPointerException e) {
            StackTraceElement[] stackTraceElements = e.getStackTrace();
            e.printStackTrace();
            System.out.println(stackTraceElements.getClass());
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Selesai");
        }
    }

    static public void validate(LoginRequest loginRequest) throws ValidationException {
        if(loginRequest.username() == null) {
            throw new NullPointerException("Username tidak boleh null");
        } else if(loginRequest.username().isBlank()) {
            throw new ValidationException("Username tidak boleh kosong");
        } else if(loginRequest.password() == null) {
            throw new NullPointerException("Password tidak boleh null");
        } else if(loginRequest.password().isBlank()) {
            throw new ValidationException("Password tidak boleh kosong");
        }
    }
}

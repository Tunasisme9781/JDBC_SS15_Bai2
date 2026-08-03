public class InvalidCreditsException extends Exception {

    public InvalidCreditsException(String message) {
        super(message);
    }

    public static void validateCredits(int credits) throws InvalidCreditsException {
        if (credits < 0 || credits > 10) {
            throw new InvalidCreditsException("Số tín chỉ không hợp lệ (phải từ 0 đến 10)!");
        }
    }
}

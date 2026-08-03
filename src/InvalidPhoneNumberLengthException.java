public class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhone(String phone)
            throws InvalidPhoneNumberLengthException {

        phone = phone.trim();

        // Kiểm tra độ dài
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai độ dài (phải có đúng 10 chữ số)");
        }

        // Kiểm tra ký tự
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ");
            }
        }
    }
}
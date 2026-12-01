public class NonEmptyValidator extends Validator {
    @Override
    public boolean isValid(String text) {
        return text != null && !text.isBlank();
    }
}
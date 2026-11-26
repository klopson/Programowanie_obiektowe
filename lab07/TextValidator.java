public class TextValidator extends Validator{
    @Override
    public boolean isValid(String value) {

        return value != null && !value.isBlank();
    }
}

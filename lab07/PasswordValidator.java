public class PasswordValidator {
    private class ValidationResult{
        private boolean valid;
        private String message;

        public ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }
    public void check(String password){
        if (password.length() >= 8){
           ValidationResult result = new ValidationResult(true,"Valid password!");
            System.out.println(result.valid + " "+ result.message);

        }
    }

}

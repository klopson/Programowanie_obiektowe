public class Main {
    static void main(String[] args) {
        z1();
        z2();
        z3();
        z4();
        z5();
        z6();
        z7();
        z8();
        z9();
        z10();
        z11();
        z12();
        z13();

    }
    public static void z1() {
        System.out.println("Zadanie 1");
        try {
            int number = Integer.parseInt("abc");
            System.out.println(number);
        }catch (NumberFormatException exception){
            System.out.println("niepoprawny format liczbyy");
        }


    }
    public static int divide(int a, int b)
    {
      return a/b;
        }

    public static void z2() {
        System.out.println("Zadanie 2");
        try{
            int wynik = divide(6,0);
            System.out.println(wynik);
        }catch (ArithmeticException exception){
            System.out.println("nie dziel przez 0");
        }

    }
    public static void checkAge(int age){
        if (age < 18){
            throw new IllegalArgumentException("jesteś za młody bambiku");
        }
            System.out.println("wiek: " + age);

    }
    public static void z3() {
        System.out.println("Zadanie 3");
        int[] ages = {-10,15, 18, 25};

        for (int age : ages) {
            try {
                checkAge(age);
            } catch (IllegalArgumentException e) {
                System.out.println("Błąd dla wieku " + age + ": " + e.getMessage());
            }
        }
    }
    public static void validateEmail(String email) throws InvalidEmailException {

        if (email == null || !email.contains("@")) {

            throw new InvalidEmailException(
                    "Niepoprawny adres e-mail."
            );
        }
    }
    public static void z4() {
        System.out.println("Zadanie 4");
        try {
            validateEmail("klopson");
        }catch (InvalidEmailException exception){
            System.out.println(exception.getMessage());
        }

    }
    public static void z5() {
        System.out.println("Zadanie 5");
        BankAccount bankAccount = new BankAccount(16000.0);
        try {
            bankAccount.withdraw(153000.0);
        } catch (InsufficientFundsException e){
            System.out.println("Błąd konta: " + e.getMessage());
        }
    }
    public static void z6() {
        System.out.println("Zadanie 6");
        try {
            int x = Integer.parseInt("abc");
        }
        catch (NumberFormatException e){
            System.out.println("NumberFormatException");
        } catch (RuntimeException e){
            System.out.println("RuntimeException");
        }catch (Exception e){
        System.out.println("Exception");
    }

    }
    public static void z7() {
        System.out.println("Zadanie 7");
        String[] tablica = {"10","kot"};
        try {
            int liczba = Integer.parseInt(tablica[5]);
            System.out.println(liczba);
        }catch (NumberFormatException | IndexOutOfBoundsException exception){
            System.out.println("Coś jest tu nie tak");
        }

    }

    public static void z8() {
        System.out.println("Zadanie 8");


    }
    public static void z9() {
        System.out.println("Zadanie 9");

    }

    public static void z10() {
        System.out.println("Zadanie 10");

    }
    public static void z11() {
        System.out.println("Zadanie 11");


    }
    public static void z12(){
        System.out.println("Zadanie 12");

    }

    public static void z13(){
        System.out.println("Zadanie 13");

    }
}
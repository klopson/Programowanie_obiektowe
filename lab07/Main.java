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


    }
    public static void z1() {
        System.out.println("Zadanie 1");
        Computer.Specifications specyfications = new Computer.Specifications(16,256,"Pentium");
        specyfications.print();
    }
    public static void z2() {
        System.out.println("Zadanie 2");
        BankAccount account = new BankAccount("Yakub",100.0);
        BankAccount.Transcation transcation = account.new Transcation("leki",500.0);
        BankAccount account2 = new BankAccount("Anna",100.0);
        BankAccount.Transcation transcation2 = account2.new Transcation("dragi",300.0);
        transcation.print();
        transcation2.print();
    }
    public static void z3() {
        System.out.println("Zadanie 3");
        Company company = new Company("Jabol company");
        Company.Department department = company.new Department("Jabol making");
        department.printNames();



    }
    public static void z4() {
        System.out.println("Zadanie 4");
        PasswordValidator validator = new PasswordValidator();
        validator.check("Polako12!");
    }
    public static void validateNames(String[] names){
        class NameValidator{
            boolean isValid(String name){
                if(name != null && !name.isEmpty() && name.length() >= 3)
                {
                    return true;
                }
                else {return false;}
            }

        }
        NameValidator validator = new NameValidator();
        for(String name:names){
            if (validator.isValid(name)){
                System.out.println(name);
            }
            else {
                System.out.println("niepoprawne");
            }
        }
    }
    public static void z5() {
        System.out.println("Zadanie 5");
        String[] namess = {"ELo","hau","67",""};
        validateNames(namess);

    }

    public static void z6() {
        System.out.println("Zadanie 6");
        int minimumLength = 5;


        class Validator {

            public boolean isValid(String value) {
                return value != null
                        && value.length()
                        >= minimumLength;
            }
        }
        Validator validator = new Validator();
        System.out.println(validator.isValid("dupa"));

    }
    public static void z7() {
        System.out.println("Zadanie 7");
        Validator emailValidator = new Validator() {
            @Override
            public boolean isValid(String value) {
                return value != null && value.contains("@");
            }
        };
        System.out.println(emailValidator.isValid("Jacob"));
        System.out.println(emailValidator.isValid("Jacob@gmail.com"));
    }
    public static void z8() {
        System.out.println("Zadanie 8");
        Button button = new Button();
        button.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("PRzycisk wybuchl");
            }
        });
        button.click();
    }
    public static void z9() {
        System.out.println("Zadanie 9");
        Task task = new Task(){
            private int counter = 0;
            @Override
            public void execute() {
                this.counter++;
                System.out.println("Wywolanie nr: " + this.counter);
            }
        };
        task.execute();
        task.execute();
        task.execute();
    }
    public static void z10() {
        System.out.println("Zadanie 10");
        Validator first = new TextValidator();
        Validator second = new TextValidator();
        System.out.println(first.isValid(" "));
        System.out.println(second.isValid("meow"));

    }
}

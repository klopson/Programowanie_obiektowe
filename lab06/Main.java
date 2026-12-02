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
        Shape[] shapes = {new Triangle(),new Rectangle(), new Circle()};

        for (Shape shape:shapes) {
            shape.printInformation();
        }


    }
    public static void z2() {
        System.out.println("Zadanie 2");
        Shape[] shapes = {new Triangle(),new Rectangle(), new Circle()};

        for (Shape shape:shapes) {
            shape.printInformation();
        }

    }
    public static void z3() {
        System.out.println("Zadanie 3");
        Employee dev = new Developer();
        dev.printPayslip();


    }
    public static void z4() {
        System.out.println("Zadanie 4");
        Printable[] elements = {new Invoice(), new Report(), new Ticket()};
        for (Printable printable:elements)
        {
            printable.print();
        }

    }
    public static void z5() {
        System.out.println("Zadanie 5");
        Printable printable = new Report();
        Exportable exportable = new Report();
        Savable savable = new Report();
        printable.print();
        savable.save();
        exportable.export();
    }
    public static void z6() {
        System.out.println("Zadanie 6");
        Printable report = new Report();
        Printable invoice = new Invoice();
        report.printHeader();
        invoice.printHeader();

    }
    public static void z7() {
        System.out.println("Zadanie 7");
        C c = new C();
        c.hello();

    }

    public static void z8() {
        System.out.println("Zadanie 8");
        ReadWrite TextDoc = new TextDocument();
        TextDoc.read();
        TextDoc.write();

    }
    public static void z9() {
        System.out.println("Zadanie 9");
        Sparrow sparrow = new Sparrow();
        sparrow.fly();
        sparrow.eat();
        Penguin penguin = new Penguin();
        penguin.eat();
    }

    public static void z10() {
        System.out.println("Zadanie 10");

    }
    public static void z11() {
        System.out.println("Zadanie 11");
        Car car = new Car();
        Engine engine = new Engine();
        car.start(engine);

    }
    public static void z12(){
        System.out.println("Zadanie 12");

    }

    public static void z13(){
        System.out.println("Zadanie 13");

    }
}
public class Computer {
    private String model;

    public Computer(String model) {
        this.model = model;
    }

    static class Specifications{
        int ramGB;
        int diskGb;
        String processor;

        public Specifications(int ramGB, int diskGb, String processor) {
            this.ramGB = ramGB;
            this.diskGb = diskGb;
            this.processor = processor;
        }

        public void print(){
            System.out.println("Ram " + ramGB + " Dysk" + diskGb + " procesor " + processor);
        }
    }
}

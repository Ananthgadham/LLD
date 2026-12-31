package isp;

public class BadDesign {
    interface Machine {
        void print();
        void scan();
        void fax();
    }

    static class BasicPrinter implements Machine {
        public void print() {
            System.out.println("Printing");
        }

        public void scan() {
            // Not supported
        }

        public void fax() {
            // Not supported
        }
    }

    public static void main(String[] args) {
        Machine printer = new BasicPrinter();
        printer.print();
    }
}

package isp;

interface Printer {
    void print();
}

interface Scanner {
    void scan();
}

interface Fax {
    void fax();
}

class BasicPrinter implements Printer {
    public void print() {
        System.out.println("Printing");
    }
}

class AdvancedPrinter implements Printer, Scanner, Fax {
    public void print() {
        System.out.println("Printing");
    }

    public void scan() {
        System.out.println("Scanning");
    }

    public void fax() {
        System.out.println("Faxing");
    }
}

public class GoodDesign {
    public static void main(String[] args) {
        Printer basic = new BasicPrinter();
        basic.print();

        AdvancedPrinter advanced = new AdvancedPrinter();
        advanced.print();
        advanced.scan();
        advanced.fax();
    }
}

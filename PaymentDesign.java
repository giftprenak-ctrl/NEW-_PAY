package paymentdesign;

public class PaymentDesign {
    public static void main(String[] args) {
        // verification methods
        verificationinterface bankverification = new bankverification();
        verificationinterface mobileverification = new mobileverification(); 
// Fixed: mobileverification (lowercase v)

        // paymentmethods
        paymentmethods bankPayment = new paymentmethods(bankverification);
        paymentmethods mobilePayment = new paymentmethods(mobileverification);

        // processors
        PaymentProcessor processor = new PaymentProcessor();
        processor.addPayment(bankPayment);
        processor.addPayment(mobilePayment);
        
        double[] amounts = {1000.50, 2500.75};
        processor.processPayments(amounts);
    }

    
}

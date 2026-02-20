package paymentdesign;

public class PaymentDesign {
    public static void main(String[] args) {
        double total = 120000;

        double bankAmount = total * 0.40;
       double mobileAmount = total * 0.60;

            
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
        
        double[] amounts = {bankAmount, mobileAmount};
        processor.processPayments(amounts);
    }

    
}

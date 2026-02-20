
package paymentdesign;
 import java.util.ArrayList;
 import java.util.List;

public class PaymentProcessor {
        private List<paymentinterface> payments = new ArrayList<>();
        public void addPayment(paymentinterface payment){
            payments.add(payment);
        }
        public void processPayments(double[] amounts){
            for (int i = 0; i< payments.size(); i++){
                payments.get(i).pay(amounts[i]);
            }
            System.out.println("One consolidated reciept generated");
        }
}

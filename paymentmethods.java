package paymentdesign;

public class paymentmethods implements paymentinterface {
    private verificationinterface verification;
     public paymentmethods(verificationinterface verification){
        this.verification =verification;
    }
    public void pay(double amount) {
        if (verification.verify()){
            System.out.println("PAID UGX" + amount);
        }
    }
    }
    

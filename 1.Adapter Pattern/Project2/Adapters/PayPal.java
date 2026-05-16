package Project2.Adapters;

import Project2.PaymentProcessor;
import Project2.ThirdPartyGateways.PaypalGateway;

public class PayPal implements PaymentProcessor {
    private PaypalGateway paypalGateway;
    
    public PayPal(PaypalGateway p){
        this.paypalGateway = p;
    }

    @Override
    public void pay(double amount){
        paypalGateway.sendPayment(amount);
    }
    
}

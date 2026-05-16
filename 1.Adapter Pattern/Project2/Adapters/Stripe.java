package Project2.Adapters;
import Project2.PaymentProcessor;
import Project2.ThirdPartyGateways.StripeGateway;

public class Stripe implements PaymentProcessor{

    private StripeGateway gateway;
    public Stripe(StripeGateway g){
        this.gateway = g;
    }

    @Override
    public void pay(double amount){
        gateway.chargeCustomer(amount);
    }

}
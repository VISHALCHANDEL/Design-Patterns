package Project2.ThirdPartyGateways;

public class StripeGateway {
    public void chargeCustomer(double amount){
        System.out.println("Payment of Rs: "+ amount + " done using Stripe");
    }
}

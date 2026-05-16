package Project2.Adapters;

import Project2.PaymentProcessor;
import Project2.ThirdPartyGateways.RazorpayGateway;

public class Razor implements PaymentProcessor{
  private RazorpayGateway razorpayGateway;
  
  public Razor(RazorpayGateway r){
    this.razorpayGateway = r;
  }

  @Override
  public void pay(double amount){
    razorpayGateway.makePayment(amount);
    
  }
}

package Project2;

import java.util.Scanner;

import Project2.Adapters.PayPal;
import Project2.Adapters.Razor;
import Project2.Adapters.Stripe;
import Project2.ThirdPartyGateways.PaypalGateway;
import Project2.ThirdPartyGateways.RazorpayGateway;
import Project2.ThirdPartyGateways.StripeGateway;

public class Main {
    public static void main(String[]args){
        PaymentProcessor razorpay = new Razor(new RazorpayGateway());
        PaymentProcessor stripe = new Stripe(new StripeGateway());
        PaymentProcessor paypal = new PayPal(new PaypalGateway());
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Select Payment Method");
        System.out.println("1.RazorPay");
        System.out.println("2.PayPal");
        System.out.println("3.Stripe");

        int number = sc.nextInt();
        
        switch (number) {
            case 1 -> {
                System.out.println("Enter amount:");
                 double amount = sc.nextDouble();
                 razorpay.pay(amount);
            }
            case 2 ->{
                 System.out.println("Enter amount:");
                 double amount = sc.nextDouble();
                 paypal.pay(amount);
            }
            case 3 ->{
                 System.out.println("Enter amount:");
                 double amount = sc.nextDouble();
                 stripe.pay(amount);
            }
        }
        
        
    }
}

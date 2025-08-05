package com.example.designpattern.StrategyPattern;

interface PaymentStrategy {
    void processPayment();
}

class CreditCardPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Making payment via credit card");
    }
}


class DebitCardPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Making payment via dedit card");
    }
}


class PaymentService {
    private PaymentStrategy paymentStrategy;
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    public void pay() {
        paymentStrategy.processPayment();
    }
}

public class WithStrategyPattern {

    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();

        paymentService.setPaymentStrategy(new CreditCardPayment());
        paymentService.pay();

        paymentService.setPaymentStrategy(new DebitCardPayment());
        paymentService.pay();
    }
}

import PaymentTypeLogic.PaymentProcessor;

public class CheckOutPage {
    public void pay(PaymentNetwork paymentNetwork, double amount) {
        PaymentProcessor paymentProcessor = PaymentFactory.getPaymentLogic(paymentNetwork);
        paymentProcessor.pay(amount);
    }
}

import PaymentTypeLogic.PaymentProcessor;

public class CheckOutPage {
    public void pay(String type, double amount) {
        PaymentProcessor paymentProcessor = PaymentFactory.getPaymentLogic(type);
        paymentProcessor.pay(amount);
    }
}

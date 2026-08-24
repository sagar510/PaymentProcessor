import PaymentTypeLogic.PaymentProcessor;
import PaymentTypeLogic.impls.IMPSPayment;
import PaymentTypeLogic.impls.UPIPayment;

public class PaymentFactory {

    public static PaymentProcessor getPaymentLogic(String type) {
        if (type.equals("UPI")) {
            return new UPIPayment();
        } else if (type.equals("IMPS")) {
            return new IMPSPayment();
        }

        return null;
    }

}

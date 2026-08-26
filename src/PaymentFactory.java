import PaymentTypeLogic.PaymentProcessor;
import PaymentTypeLogic.impls.IMPSPayment;
import PaymentTypeLogic.impls.RUPAYPayment;
import PaymentTypeLogic.impls.UPIPayment;

public class PaymentFactory {

    public static PaymentProcessor getPaymentLogic(PaymentNetwork paymentNetwork) {
        switch (paymentNetwork){
            case UPI -> {
                return new UPIPayment();
            }
            case IMPS -> {
                return new IMPSPayment();
            }
            case RUPAY -> {
                return new RUPAYPayment();
            }
            default -> throw new RuntimeException("No such payment network exist");
        }
    }
}

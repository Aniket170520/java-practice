package designpattern.structural.adapter;

public class PaymentAdapter implements Payment{
    private final USPaymentService paymentService = new USPaymentService();

    @Override
    public void Pay(double amount) {
        double dollar = amount/95;
        paymentService.makePayment(dollar);
    }
}



class PaypalPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment: " + amount + " CFA");
        // Logique spécifique à PayPal (ex. : authentification compte, appel API PayPal...)
    }
}
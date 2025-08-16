public class CreditPaymentService {
    public int calculate(int years, double yearPercent, int creditAmount) {
        double monthPercent = yearPercent / (100 * 12);
        int months = years * 12;
        double monthPayment = creditAmount * monthPercent / (1 - Math.pow((1 + monthPercent), -1 * months));
        return (int) monthPayment;
    }
}

public class Main {
    public static void main(String[] args) {
        int years = 1;
        double YearPercent = 9.99;
        int creditAmount = 1_000_000;
        CreditPaymentService service = new CreditPaymentService();
        int monthPayment = service.calculate(years, YearPercent, creditAmount);
        System.out.println("Срок кредита:" + years + "г." + "\nВаш ежемесячный платеж: " + monthPayment + "р.");
        System.out.println("Срок кредита:" + 2 + "г." + "\nВаш ежемесячный платеж: " + service.calculate(2, YearPercent, creditAmount) + "р.");
        System.out.println("Срок кредита:" + 3 + "г." + "\nВаш ежемесячный платеж: " + service.calculate(3, YearPercent, creditAmount) + "р.");
    }
}
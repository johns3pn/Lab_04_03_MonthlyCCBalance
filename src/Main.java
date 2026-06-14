//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double balance = 5000.00;
        double annualRate = 0.17;
        double monthlyRate = annualRate / 12;

        double month1Interest = balance * monthlyRate;
        double balanceAfterMonth1 = balance + month1Interest;

        double month2Interest = balanceAfterMonth1 * monthlyRate;

        System.out.println("Starting Balance: $" + balance);
        System.out.println("Month 1 Interest: $" + month1Interest);
        System.out.println("Balance After Month 1: $" + balanceAfterMonth1);
        System.out.println("Month 2 Interest: $" + month2Interest);
    }
}

package lesson10.task2;

public class MortgageAmountValidationRule extends ValidationRule<Integer> {

    public static final int MIN_AMOUNT = 1_000_000;
    public static final int MAX_AMOUNT = 10_000_000;

    public MortgageAmountValidationRule(Integer value) {
        super(value, "Минимальный размер ипотеки - 1.000.000, а максимальный - 10.000.000");
    }

    @Override
    public boolean isValid() {
        return value >= MIN_AMOUNT && value <= MAX_AMOUNT;
    }
}

import java.util.Arrays;

public class DailyBalanceCalculator {

    public static double[] computeDailyBalances(double initialCapital,
                                                double[] factors) {

        double[] copy = Arrays.copyOf(factors, factors.length);

        Arrays.parallelPrefix(copy, (a,b)->a*b);

        for(int i=0;i<copy.length;i++)
            copy[i] *= initialCapital;

        return copy;
    }

    public static void main(String[] args) {

        double[] factors={1.01,0.99,1.02};

        System.out.println(Arrays.toString(
                computeDailyBalances(1000,factors)
        ));
    }
}
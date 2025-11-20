package stats;

import java.util.List;

public class RunningSummary implements StatSummary {
    private int count = 0;
    private double runningSum = 0.0;
    private double runningSquareSum = 0.0;

    @Override
    public double mean() {
        if (count ==0) throw new NotEnoughDataException("Need at least one value for mean, we have zero, we have " + count);
        return runningSum/count;
    }

    @Override
    public int n() {return count;}

    @Override
    public double sum() {return runningSum;}

    @Override
    public double standardDeviation() {
        if (count < 2) throw new NotEnoughDataException("Need at least two values to calculate standard deviation");
        double variance = (runningSquareSum - (runningSum * runningSum) / count) / (count - 1);
        return Math.sqrt(variance);
    }

    @Override
    public StatSummary add(double value) {
        runningSum += value;
        runningSquareSum += value*value;
        count++;
        return this;
    }

    @Override
    public StatSummary add(Number value) {
        return this.add(value.doubleValue());
    }

    @Override
    public StatSummary add(List<? extends Number> values) {
        for (Number value : values) {
            add(value.doubleValue());
        }
        return this;
    }
}

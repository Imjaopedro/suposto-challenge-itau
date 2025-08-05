package com.testeTecnico.Itau.estatistica;

import org.springframework.stereotype.Component;

import java.util.DoubleSummaryStatistics;

@Component
public class Estatistica {

    private long count;
    private double sum;
    private double avg;
    private double min;
    private double max;

    Estatistica(){}
    Estatistica(DoubleSummaryStatistics estatistica){
        this.avg = estatistica.getAverage();
        this.max = estatistica.getMax();
        this.count = estatistica.getCount();
        this.min = estatistica.getMin();
        this.sum = estatistica.getSum();

    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public double getSum() {
        return sum;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public double getAvg() {
        return avg;
    }

    public void setAvg(double avg) {
        this.avg = avg;
    }

    public double getMin() {
        return min;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public double getMax() {
        return max;
    }

    public void setMax(double max) {
        this.max = max;
    }
}

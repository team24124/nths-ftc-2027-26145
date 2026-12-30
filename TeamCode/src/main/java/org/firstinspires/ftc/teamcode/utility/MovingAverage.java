package org.firstinspires.ftc.teamcode.utility;

public class MovingAverage {
    private final double[] window;
    private double sum = 0.0;
    private int index = 0;
    private int count = 0;

    public MovingAverage(int size) {
        this.window = new double[size];
    }

    public double next(double val) {
        if (count == window.length) {
            sum -= window[index];
        } else {
            count++;
        }

        window[index] = val;
        sum += val;
        index = (index + 1) % window.length;

        return sum / count;
    }

    public double getCount() {return count;}

    public double getAverage() {
        return count == 0 ? 0.0 : sum / count;
    }

    public void reset() {
        sum = 0.0;
        index = 0;
        count = 0;
    }
}

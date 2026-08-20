

import java.util.*;



public class LinearRegression {
    
    public double m; // slope
    public double b; // y-intercept

    public void fit2Arrays(double[] x, double[] y) {
        double sumX = 0; // contains the sum of all x values
        double sumY = 0; // contains the sum of all y values
        double sumXY = 0; // contains the sum of all x * y values
        double sumX2 = 0; // contains the sum of all x^2 values

        int n = x.length; // size of the data

        for (int i = 0; i < x.length; i++) {
            sumX += x[i];
            sumY += y[i];
            sumXY += x[i] * y[i];
            sumX2 += Math.pow(x[i], 2);
        }

        m = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        b = (sumY - m * sumX) / n;

    }

    public void fitList(List<Double[]> data) {
        double sumX = 0; // contains the sum of all x values
        double sumY = 0; // contains the sum of all y values
        double sumXY = 0; // contains the sum of all x * y values
        double sumX2 = 0; // contains the sum of all x^2 values

        int n = data.size(); // size of the data

        for (Double[] point : data) {
            sumX += point[0];
            sumY += point[1];
            sumXY += point[0] * point[1];
            sumX2 += Math.pow(point[0], 2);
        }

        m = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        b = (sumY - m * sumX) / n;
    }

    public double f(double x){
        return (m * x + b);
    }

    public String returnEquation(){
        return m + "x + " + b;
    }
    
}
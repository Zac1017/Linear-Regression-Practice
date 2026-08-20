

import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        List<Double[]> data = new ArrayList<>();

        data.add(new Double[] {1.0, 2.0});
        data.add(new Double[] {2.0, 3.5});
        data.add(new Double[] {3.0, 5.0});

        double[] x = {1.0, 2.0, 3.0};
        double[] y = {2.0, 3.5, 5.0};

        LinearRegression lr = new LinearRegression();

        lr.fit2Arrays(x, y);
        lr.fitList(data);

        System.out.println(lr.returnEquation());
     



    }
}
package backend.service;

import jakarta.inject.Singleton;

import java.util.List;

@Singleton
public class CheckPoint {

    public boolean checkPoint(Double x, Double y, Double r) {

        if (x == null || y == null || r == null) {
            return false;
        }

        //прямоугольник
        if (x <= r && x >= 0 && y <= (r/2) && y >= 0) {
            return true;
        }
        //четверть круга
        if (x <= 0 && y <= 0 && (x*x + y*y) <= r*r) {
            return true;
        }

        //треугольник
        if (y >= 0 && x <= 0 && y <= (0.5*r + 0.5 * x)) {
            return true;
        }
        return false;

    }
}

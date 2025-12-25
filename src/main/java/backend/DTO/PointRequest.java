package backend.DTO;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotNull;

@Serdeable
public class PointRequest {
    @NotNull(message = "X isn`t chosen")
    private Double x;

    @NotNull(message = "Y isn`t chosen")
    private Double y;

    @NotNull(message = "R isn`t chosen")
    private Double r;

    public Double getR() {
        return r;
    }

    public Double getX() {
        return x;
    }

    public Double getY() {
        return y;
    }

    public void setX(Double x) {
        this.x = x;
    }

    public void setY(Double y) {
        this.y = y;
    }

    public void setR(Double r) {
        this.r = r;
    }
}

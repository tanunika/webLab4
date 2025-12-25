package backend.DTO;


import io.micronaut.serde.annotation.Serdeable;

import java.sql.Timestamp;

@Serdeable
public class ResultDTO {

    private Long id;
    private Double x, y, r;
    private Boolean checkPoint;
    private Timestamp timeCheck;
    private Long execTime;

    public Long getId() {
        return id;
    }

    public Double getX() {
        return x;
    }

    public Double getY() {
        return y;
    }

    public Double getR() {
        return r;
    }

    public Boolean getCheckPoint() {
        return checkPoint;
    }

    public Timestamp getTimeCheck() {
        return timeCheck;
    }

    public Long getExecTime() {
        return execTime;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setCheckPoint(Boolean checkPoint) {
        this.checkPoint = checkPoint;
    }

    public void setTimeCheck(Timestamp timeCheck) {
        this.timeCheck = timeCheck;
    }

    public void setExecTime(Long execTime) {
        this.execTime = execTime;
    }
}


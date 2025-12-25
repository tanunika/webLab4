package backend.domain;

import io.micronaut.serde.annotation.Serdeable;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.sql.Timestamp;

import static jakarta.persistence.GenerationType.AUTO;

@Serdeable //сериализация и десериализация объектов
@Entity
@Table(name = "results")
public class Results {

    @Id //указание на первичный ключ
    @GeneratedValue(strategy = AUTO)
    private Long id;

    @NotNull
    @Column(name = "x", nullable = false)
    private Double x;

    @NotNull
    @Column(name = "y", nullable = false)
    @DecimalMin(message = "Y cannot be lower than -5", value = "-5")
    @DecimalMax(message = "Y cannot be higher than 3", value = "3")
    private Double y;

    @NotNull
    @Column(name = "r", nullable = false)
    private Double r;

    @NotNull
    @Column(name = "hit", nullable = false)
    private Boolean hit;

    @NotNull
    @Column(name = "time_check", nullable = false)
    private Timestamp timeCheck;

    @NotNull
    @Column(name = "exec_time", nullable = false)
    private Integer execTime;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    public Results() {}

    public Results(@NotNull Double x,
                   @NotNull Double y,
                   @NotNull Double r,
                   @NotNull Boolean hit,
                   @NotNull Timestamp timeCheck,
                   @NotNull Integer execTime,
                   Users user) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.timeCheck = timeCheck;
        this.execTime = execTime;
        this.user = user;
    }

    public Long getId() {return id;}
    public Double getX() {return x;}
    public Double getY() {return y;}
    public Double getR() {return r;}
    public Boolean getHit() {return hit;}
    public  Timestamp getTimeCheck() {return timeCheck;}
    public Integer getExecTime() {return execTime;}
    public Users getUser() {return user;}

    public void setId(Long id) {this.id = id;}
    public void setX(Double x) {this.x = x;}
    public void setY(Double y) {this.y = y;}
    public void setR(Double r) {this.r = r;}
    public void setHit(Boolean hit) {this.hit = hit;}
    public void setTimeCheck(Timestamp timeCheck) {this.timeCheck = timeCheck;}
    public void setExecTime(Integer execTime) {this.execTime = execTime;}
    public void setUser(Users user) {this.user = user;}

    @Override
    public String toString() {
        return "Results{" +
                "id=" + id +
                ", x='" + x + '\'' +
                ", y='" + y + '\'' +
                ", r='" + r + '\'' +
                ", hit='" + hit + '\'' +
                ", time_check='" + timeCheck + '\'' +
                ", exec_time='" + execTime + '\'' +
                '}';
    }

}

/*CREATE TABLE IF NOT EXISTS results (
        id SERIAL PRIMARY KEY,
        x DOUBLE PRECISION NOT NULL,
        y DOUBLE PRECISION NOT NULL,
        r DOUBLE PRECISION NOT NULL,
        hit BOOLEAN NOT NULL,
        timeCheck TIMESTAMP NOT NULL,
        exec_time BIGINT NOT NULL,
        user_id INTEGER NOT NULL,

        FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE

); */
package cst8218.pate1541.bouncergame.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity
public class Bouncer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    public static final int FRAME_WIDTH = 500;
    public static final int FRAME_HEIGHT = 500;
    public static final int INITIAL_SIZE = 30;
    public static final int MAX_SPEED = 10;
    public static final int GRAVITY_ACCEL = 1;
    public static final int DECAY_RATE = 1;

    @Min(0)
    @Max(FRAME_WIDTH)
    private Integer x;

    @Min(0)
    @Max(FRAME_HEIGHT)
    private Integer y;

    @Min(-MAX_SPEED)
    @Max(MAX_SPEED)
    private Integer ySpeed;

    @Min(1)
    private Integer size;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getX() { return x; }
    public void setX(Integer x) { this.x = x; }

    public Integer getY() { return y; }
    public void setY(Integer y) { this.y = y; }

    public Integer getySpeed() { return ySpeed; }
    public void setySpeed(Integer ySpeed) { this.ySpeed = ySpeed; }

    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }

    public void timeStep() {

        if (y == null || ySpeed == null) {
            return;
        }

        if (y == FRAME_HEIGHT && ySpeed == 0) {
            return;
        }

        ySpeed = ySpeed + GRAVITY_ACCEL;

        if (ySpeed > MAX_SPEED) {
            ySpeed = MAX_SPEED;
        }

        if (ySpeed < -MAX_SPEED) {
            ySpeed = -MAX_SPEED;
        }

        y = y + ySpeed;

        if (y >= FRAME_HEIGHT) {

            y = FRAME_HEIGHT;

            if (ySpeed > 0) {
                ySpeed = -Math.max(0, ySpeed - DECAY_RATE);
            }

        }

        else if (y <= 0) {
        y = 0;

            if (ySpeed < 0) {
                ySpeed = Math.max(0, -ySpeed - DECAY_RATE);
            }
        }

    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {

        if (!(object instanceof Bouncer)) {
            return false;
        }

        Bouncer other = (Bouncer) object;

        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }

        return true;

    }

    @Override
    public String toString() {
        return "cst8218.pate1541.bouncergame.entity.Bouncer[ id=" + id + " ]";
    }

}

package cst8218.pate1541.bouncergame.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BouncerTest {

    private Bouncer bouncer;

    @BeforeEach
    void createBouncer() {
        bouncer = new Bouncer();
        bouncer.setX(100);
        bouncer.setY(100);
        bouncer.setySpeed(0);
        bouncer.setSize(30);
    }

    @Test
    void gravityIncreasesDownwardSpeedAndMovesBouncerDown() {
        bouncer.timeStep();

        assertEquals(1, bouncer.getySpeed());
        assertEquals(101, bouncer.getY());
    }

    @Test
    void movingUpSlowsDownBecauseOfGravity() {
        bouncer.setySpeed(-5);

        bouncer.timeStep();

        assertEquals(-4, bouncer.getySpeed());
        assertEquals(96, bouncer.getY());
    }

    @Test
    void speedJustBelowMaximumReachesMaximum() {
        bouncer.setySpeed(Bouncer.MAX_SPEED - 1);

        bouncer.timeStep();

        assertEquals(Bouncer.MAX_SPEED, bouncer.getySpeed());
        assertEquals(100 + Bouncer.MAX_SPEED, bouncer.getY());
    }

    @Test
    void speedAtMaximumDoesNotGrowAnyFurther() {
        bouncer.setySpeed(Bouncer.MAX_SPEED);

        bouncer.timeStep();

        assertEquals(Bouncer.MAX_SPEED, bouncer.getySpeed());
        assertEquals(100 + Bouncer.MAX_SPEED, bouncer.getY());
    }

    @Test
    void upwardSpeedBeyondMaximumIsClamped() {
        bouncer.setySpeed(-15);

        bouncer.timeStep();

        assertEquals(-Bouncer.MAX_SPEED, bouncer.getySpeed());
        assertEquals(100 - Bouncer.MAX_SPEED, bouncer.getY());
    }

    @Test
    void hittingTheFloorStopsAtTheFloorAndBouncesUpWithLessSpeed() {
        bouncer.setY(495);
        bouncer.setySpeed(9);

        bouncer.timeStep();

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(-(Bouncer.MAX_SPEED - Bouncer.DECAY_RATE), bouncer.getySpeed());
    }

    @Test
    void landingExactlyOnTheFloorAlsoBounces() {
        bouncer.setY(490);
        bouncer.setySpeed(9);

        bouncer.timeStep();

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(-9, bouncer.getySpeed());
    }

    @Test
    void hittingTheCeilingStopsAtTheTopAndReversesWithLessSpeed() {
        bouncer.setY(5);
        bouncer.setySpeed(-10);

        bouncer.timeStep();

        assertEquals(0, bouncer.getY());
        assertEquals(8, bouncer.getySpeed());
    }

    @Test
    void bouncerAtRestOnTheFloorStaysThere() {
        bouncer.setY(Bouncer.FRAME_HEIGHT);
        bouncer.setySpeed(0);

        for (int step = 0; step < 5; step++) {
            bouncer.timeStep();
        }

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(0, bouncer.getySpeed());
    }

    @Test
    void slowBouncerTouchingTheFloorComesToRest() {
        bouncer.setY(Bouncer.FRAME_HEIGHT - 1);
        bouncer.setySpeed(0);

        bouncer.timeStep();

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(0, bouncer.getySpeed());
    }

    @Test
    void droppedBouncerEventuallyComesToRestOnTheFloor() {
        bouncer.setY(0);
        bouncer.setySpeed(0);

        for (int step = 0; step < 1000; step++) {
            bouncer.timeStep();
        }

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(0, bouncer.getySpeed());
    }

    @Test
    void eachBounceIsLowerThanThePreviousOne() {
        bouncer.setY(0);
        bouncer.setySpeed(0);
        int previousTop = -1;
        int bouncesSeen = 0;
        int lowestThisFlight = Bouncer.FRAME_HEIGHT;

        for (int step = 0; step < 1000 && bouncesSeen < 3; step++) {
            bouncer.timeStep();
            lowestThisFlight = Math.min(lowestThisFlight, bouncer.getY());
            if (bouncer.getY() == Bouncer.FRAME_HEIGHT && bouncer.getySpeed() < 0) {
                if (previousTop >= 0) {
                    assertTrue(lowestThisFlight > previousTop,
                            "bounce " + bouncesSeen + " peaked at " + lowestThisFlight + " but the previous peak was " + previousTop);
                    bouncesSeen++;
                }
                previousTop = lowestThisFlight;
                lowestThisFlight = Bouncer.FRAME_HEIGHT;
            }
        }

        assertEquals(3, bouncesSeen);
    }

    @Test
    void timeStepDoesNothingWithoutAPosition() {
        bouncer.setY(null);
        bouncer.setySpeed(4);

        bouncer.timeStep();

        assertNull(bouncer.getY());
        assertEquals(4, bouncer.getySpeed());
    }

    @Test
    void timeStepDoesNothingWithoutASpeed() {
        bouncer.setySpeed(null);

        bouncer.timeStep();

        assertEquals(100, bouncer.getY());
        assertNull(bouncer.getySpeed());
    }

    @Test
    void timeStepNeverChangesXOrSize() {
        bouncer.setySpeed(7);

        for (int step = 0; step < 50; step++) {
            bouncer.timeStep();
        }

        assertEquals(100, bouncer.getX());
        assertEquals(30, bouncer.getSize());
    }

    @Test
    void bouncersWithTheSameIdAreEqual() {
        Bouncer first = new Bouncer();
        first.setId(7L);
        first.setY(10);
        Bouncer second = new Bouncer();
        second.setId(7L);
        second.setY(400);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void bouncersWithDifferentIdsAreNotEqual() {
        Bouncer first = new Bouncer();
        first.setId(7L);
        Bouncer second = new Bouncer();
        second.setId(8L);

        assertNotEquals(first, second);
    }
}

/*
 * BouncerTest.java
 * JUnit tests for the movement rules of the Bouncer entity.
 */

package com.vayu.web.entity;

import com.vayu.web.entity.Bouncer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BouncerTest {

    private Bouncer bouncer;

    /**
     * Creates a new bouncer before each test.
     */
    @BeforeEach
    void createBouncer() {
        bouncer = new Bouncer();
        bouncer.setX(100);
        bouncer.setY(100);
        bouncer.setySpeed(0);
        bouncer.setSize(30);
    }

    /**
     * Checks that gravity makes a falling bouncer faster and moves it down.
     */
    @Test
    void gravityIncreasesDownwardSpeedAndMovesBouncerDown() {
        bouncer.timeStep();

        assertEquals(1, bouncer.getySpeed());
        assertEquals(101, bouncer.getY());
    }

    /**
     * Checks that a bouncer moving up slows down because of gravity.
     */
    @Test
    void movingUpSlowsDownBecauseOfGravity() {
        bouncer.setySpeed(-5);

        bouncer.timeStep();

        assertEquals(-4, bouncer.getySpeed());
        assertEquals(96, bouncer.getY());
    }

    /**
     * Checks that a speed just below the maximum grows to the maximum.
     */
    @Test
    void speedJustBelowMaximumReachesMaximum() {
        bouncer.setySpeed(Bouncer.MAX_SPEED - 1);

        bouncer.timeStep();

        assertEquals(Bouncer.MAX_SPEED, bouncer.getySpeed());
        assertEquals(100 + Bouncer.MAX_SPEED, bouncer.getY());
    }

    /**
     * Checks that a speed at the maximum does not grow any more.
     */
    @Test
    void speedAtMaximumDoesNotGrowAnyFurther() {
        bouncer.setySpeed(Bouncer.MAX_SPEED);

        bouncer.timeStep();

        assertEquals(Bouncer.MAX_SPEED, bouncer.getySpeed());
        assertEquals(100 + Bouncer.MAX_SPEED, bouncer.getY());
    }

    /**
     * Checks that an upward speed over the maximum is brought back to the maximum.
     */
    @Test
    void upwardSpeedBeyondMaximumIsClamped() {
        bouncer.setySpeed(-15);

        bouncer.timeStep();

        assertEquals(-Bouncer.MAX_SPEED, bouncer.getySpeed());
        assertEquals(100 - Bouncer.MAX_SPEED, bouncer.getY());
    }

    /**
     * Checks that a bouncer stops at the floor and bounces up with less speed.
     */
    @Test
    void hittingTheFloorStopsAtTheFloorAndBouncesUpWithLessSpeed() {
        bouncer.setY(495);
        bouncer.setySpeed(9);

        bouncer.timeStep();

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(-(Bouncer.MAX_SPEED - Bouncer.DECAY_RATE), bouncer.getySpeed());
    }

    /**
     * Checks that landing exactly on the floor also makes the bouncer bounce.
     */
    @Test
    void landingExactlyOnTheFloorAlsoBounces() {
        bouncer.setY(490);
        bouncer.setySpeed(9);

        bouncer.timeStep();

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(-9, bouncer.getySpeed());
    }

    /**
     * Checks that a bouncer stops at the top and turns back with less speed.
     */
    @Test
    void hittingTheCeilingStopsAtTheTopAndReversesWithLessSpeed() {
        bouncer.setY(5);
        bouncer.setySpeed(-10);

        bouncer.timeStep();

        assertEquals(0, bouncer.getY());
        assertEquals(8, bouncer.getySpeed());
    }

    /**
     * Checks that a bouncer resting on the floor stays there.
     */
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

    /**
     * Checks that a slow bouncer touching the floor stops moving.
     */
    @Test
    void slowBouncerTouchingTheFloorComesToRest() {
        bouncer.setY(Bouncer.FRAME_HEIGHT - 1);
        bouncer.setySpeed(0);

        bouncer.timeStep();

        assertEquals(Bouncer.FRAME_HEIGHT, bouncer.getY());
        assertEquals(0, bouncer.getySpeed());
    }

    /**
     * Checks that a dropped bouncer stops on the floor after some time.
     */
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

    /**
     * Checks that each bounce is lower than the one before.
     */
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

    /**
     * Checks that a time step does nothing when the bouncer has no position.
     */
    @Test
    void timeStepDoesNothingWithoutAPosition() {
        bouncer.setY(null);
        bouncer.setySpeed(4);

        bouncer.timeStep();

        assertNull(bouncer.getY());
        assertEquals(4, bouncer.getySpeed());
    }

    /**
     * Checks that a time step does nothing when the bouncer has no speed.
     */
    @Test
    void timeStepDoesNothingWithoutASpeed() {
        bouncer.setySpeed(null);

        bouncer.timeStep();

        assertEquals(100, bouncer.getY());
        assertNull(bouncer.getySpeed());
    }

    /**
     * Checks that a time step never changes x or the size.
     */
    @Test
    void timeStepNeverChangesXOrSize() {
        bouncer.setySpeed(7);

        for (int step = 0; step < 50; step++) {
            bouncer.timeStep();
        }

        assertEquals(100, bouncer.getX());
        assertEquals(30, bouncer.getSize());
    }

    /**
     * Checks that two bouncers with the same id are equal.
     */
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

    /**
     * Checks that two bouncers with different ids are not equal.
     */
    @Test
    void bouncersWithDifferentIdsAreNotEqual() {
        Bouncer first = new Bouncer();
        first.setId(7L);
        Bouncer second = new Bouncer();
        second.setId(8L);

        assertNotEquals(first, second);
    }
}

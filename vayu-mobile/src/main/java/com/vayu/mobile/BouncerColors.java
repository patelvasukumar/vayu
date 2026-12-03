/*
 * BouncerColors.java
 * Gives each bouncer a color based on its id.
 */

package com.vayu.mobile;

import javafx.scene.paint.Color;

final class BouncerColors {

    private static final Color[] PALETTE = {
        Color.web("#e4572e"), Color.web("#29335c"), Color.web("#f3a712"), Color.web("#669bbc"),
        Color.web("#a8c686"), Color.web("#8e44ad"), Color.web("#16a085"), Color.web("#d35400")
    };

    /**
     * Private constructor because this class only has static methods.
     */
    private BouncerColors() {
    }

    /**
     * Returns the color for the given bouncer id.
     */
    static Color forId(long id) {
        return PALETTE[(int) Math.floorMod(id, (long) PALETTE.length)];
    }
}

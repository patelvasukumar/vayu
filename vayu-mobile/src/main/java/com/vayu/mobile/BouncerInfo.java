/*
 * BouncerInfo.java
 * Holds the id, position, speed and size of one bouncer.
 */

package com.vayu.mobile;

public record BouncerInfo(long id, int x, int y, int ySpeed, int size) {
}

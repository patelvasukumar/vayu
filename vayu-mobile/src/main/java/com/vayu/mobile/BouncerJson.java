/*
 * BouncerJson.java
 * Reads the JSON list of bouncers sent by the API.
 */

package com.vayu.mobile;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class BouncerJson {

    private static final Pattern OBJECT = Pattern.compile("\\{([^{}]*)\\}");
    private static final Pattern NUMBER_FIELD = Pattern.compile("\"(\\w+)\"\\s*:\\s*(-?\\d+|null)");

    /**
     * Private constructor because this class only has static methods.
     */
    private BouncerJson() {
    }

    /**
     * Turns the JSON text into a list of bouncers.
     */
    static List<BouncerInfo> parseList(String json) {
        String text = json == null ? "" : json.trim();
        if (!text.startsWith("[")) {
            throw new IllegalArgumentException("The server did not send a list of bouncers.");
        }
        List<BouncerInfo> bouncers = new ArrayList<>();
        Matcher objects = OBJECT.matcher(text);
        while (objects.find()) {
            Map<String, Long> fields = new HashMap<>();
            Matcher field = NUMBER_FIELD.matcher(objects.group(1));
            while (field.find()) {
                if (!"null".equals(field.group(2))) {
                    fields.put(field.group(1), Long.parseLong(field.group(2)));
                }
            }
            bouncers.add(new BouncerInfo(
                    fields.getOrDefault("id", 0L),
                    intField(fields, "x"),
                    intField(fields, "y"),
                    intField(fields, "ySpeed"),
                    intField(fields, "size")));
        }
        bouncers.sort(Comparator.comparingLong(BouncerInfo::id));
        return bouncers;
    }

    /**
     * Returns a number field of a bouncer, or 0 if it is missing.
     */
    private static int intField(Map<String, Long> fields, String name) {
        return fields.getOrDefault(name, 0L).intValue();
    }
}

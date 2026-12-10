package org.example;

/**
 * Class to manipulate string in title case
 * @author Angel Santiago Pita Munevar (2629291)
 */
public class Util {
    /**
     * Converts each word in a string to title case
     * @param str the string to convert
     * @return the string to title case
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        String stringTitleCase = "";
        String[] words = str.split(" ");

        for (int i = 0; i < words.length; i++) {
             stringTitleCase += words[i].substring(0, 1).toUpperCase() + words[i].substring(1).toLowerCase();

            if (i < words.length - 1) {
                stringTitleCase += " ";
            }
        }

        return stringTitleCase;
    }
}

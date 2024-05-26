package com.accenture.techpubs.utils;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.*;

public class StringUtilsCustom {

    private static final int bufferLimit = 2048;
    private static Random random;

    static {
        try {
            random = SecureRandom.getInstanceStrong();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    public static boolean isEmpty(String str) {
        return str == null || str.isBlank();
    }

    public static String parseDateFormat(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateWithoutMillisecondsFormat(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateForCSV(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateDDMMYYYY(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateHHMM(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("hh:mm");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateHHMMSS(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("hh:mm:ss");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateMM(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("MM");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateYYYY(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String dateS = format.format(date);
        return dateS;
    }

    public static String parseDateDDMMYYYYHHMM(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));

        String dateS = format.format(date);
        return dateS;
    }

    // to use when you want to create a mongo Id concatenating more parameters
    public static String buildId(String... params) {
        StringBuilder builder = new StringBuilder();
        for (String param : params) {
            builder.append(param);
            builder.append("-");
        }
        builder.deleteCharAt(builder.lastIndexOf("-"));
        return builder.toString();
    }

    // used to recover id from OCPP format to OCPI format
    public static String unbuildId(String id) {
        String[] chargePointId = id.split("-");
        return chargePointId[chargePointId.length - 1];
    }

    public static String checkAndTrunc(String value) {
        if (value.length() <= 2048) {
            return value;
        }
        return value.substring(0, bufferLimit);
    }

    public static String generateRandomAlphanumericString() {
        int leftLimit = 48; // numeral '0'
        int rightLimit = 122; // letter 'z'
        int targetStringLength = 10;
        //Random random = new Random();


        String generatedString = random.ints(leftLimit, rightLimit + 1).filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97)).limit(targetStringLength).collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();

        return generatedString;
    }

    public static String generateRandomAlphanumericString(int targetStringLength) {
        int leftLimit = 48; // numeral '0'
        int rightLimit = 122; // letter 'z'

        return random.ints(leftLimit, rightLimit + 1).filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97)).limit(targetStringLength).collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
    }

    public static String parseDateForCdr(Date updatedOn, String precision) {
        switch (precision.toUpperCase()) {
            case "HOURS":
                SimpleDateFormat format = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
                format.setTimeZone(TimeZone.getTimeZone("UTC"));
                String dateS = format.format(updatedOn);
                return dateS;
            case "DAY":
                SimpleDateFormat format2 = new SimpleDateFormat("yyyy.MM.dd");
                format2.setTimeZone(TimeZone.getTimeZone("UTC"));
                String dateS2 = format2.format(updatedOn);
                return dateS2;
            default:
                return null;
        }
    }

    public static String roundDigits(String number, int digitsNumAfterComma) {
        if (!number.contains(".")) {
            return number;
        }
        int lastIndex = Math.min((number.indexOf(".") + digitsNumAfterComma + 1), number.length());
        return number.substring(0, lastIndex);
    }

    public static <T> T[] addValueToArrayNoDuplicate(T[] array, T value) {
        if (List.of(array).contains(value)) {
            return array;
        }
        array = Arrays.copyOf(array, array.length + 1);
        array[array.length - 1] = value;
        return array;
    }

    public static <T> T[] addValueToArray(T[] array, T value) {
        array = Arrays.copyOf(array, array.length + 1);
        array[array.length - 1] = value;
        return array;
    }

    public static <T> T[] addArrayToArray(T[] array, T[] value) {

        for (T t : value) {
            array = addValueToArray(array, t);
        }

        return array;
    }

    public static <T> T[] addArrayToArrayNoDuplicate(T[] array, T[] value) {

        for (T t : value) {
            array = addValueToArrayNoDuplicate(array, t);
        }

        return array;
    }

    /**
     * @param n           integer to convert in string
     * @param N           number of element in string
     * @param replacement character to replace empty string
     * @return
     */
    public static String createStringWithFixedNumberOfInteger(int n, int N, char replacement) {
        StringBuilder builder = new StringBuilder();
        builder.append(n);
        while (builder.toString().length() < N) {
            builder.reverse();
            builder.append(replacement);
            builder.reverse();
        }
        return builder.toString();
    }

    public static String concatenateStrings(String separator, String... strings) {
        return String.join(separator, strings);
    }
}

package com.accenture.techpubs.utils;

import lombok.extern.log4j.Log4j2;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

@Log4j2
public class DateHelper {

    public static Date getExpiryDate(int hours) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.HOUR_OF_DAY, hours);
        return calendar.getTime();
    }

    public static Date getExpiryDate(Date date, int minutes) {
        if (date == null) {
            date = new Date();
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        calendar.add(Calendar.MINUTE, minutes);
        return calendar.getTime();
    }

    public static Date convertStringToDate(String date) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date dateS;
        try {
            dateS = format.parse(date);
        } catch (ParseException e) {
            log.info("convertString error, trying new format. Input: {}", date);
            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            format.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                dateS = format.parse(date);
            } catch (ParseException ex) {
                dateS = convertStringToDateTimeZone(date);
            }
        }
        return dateS;
    }

    public static Date convertStringToDateCET(String date) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        format.setTimeZone(TimeZone.getTimeZone("CET"));
        Date dateS;
        try {
            dateS = format.parse(date);
        } catch (ParseException e) {
            log.info("convertString error, trying new format. Input: {}", date);
            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            format.setTimeZone(TimeZone.getTimeZone("CET"));
            try {
                dateS = format.parse(date);
            } catch (ParseException ex) {
                dateS = convertStringToDateTimeZone(date);
            }
        }
        return dateS;
    }

    public static Date convertStringToDateTimeZone(String date) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");
        Date dateS;
        try {
            dateS = format.parse(date);
        } catch (ParseException e) {
            log.info("convertString error, trying new format. Input: {}", date);
            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
            dateS = format.parse(date);
        }
        return dateS;
    }

    public static String formatCurrentTimeToString() {
        String pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'";
        SimpleDateFormat df = new SimpleDateFormat(pattern);
        //	df.setTimeZone(TimeZone.getTimeZone()); //TODO
        Date today = Calendar.getInstance().getTime();
        return df.format(today);
    }


    public static Date convertStringToDateExtended(String date) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("EEE MMM dd HH:mm:ss ZZZZ yyyy", Locale.ENGLISH);
        Date dateS;
        try {
            dateS = format.parse(date);
        } catch (ParseException e) {
            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            dateS = format.parse(date);
        }
        return dateS;
    }

    public static Date addDays(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DATE, days);
        return cal.getTime();
    }

    public static Date subtractMonthsFromDate(Date date, int monthsToSubtract) {
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        localDate = localDate.minusMonths(monthsToSubtract);
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static DayOfWeek getDayOfWeek(Date date) {
        return DayOfWeek.from(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }

    public static Date convertStringWithoutTimestampToDate(String dateString) {
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        Date startDate = null;
        try {
            startDate = format.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return startDate;

    }

    public static boolean validateDate(String dateString) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        try {
            LocalDate date = LocalDate.parse(dateString, format);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean validateIsoDate(String dateString) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        try {
            LocalDate date = LocalDate.parse(dateString, format);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static String convertDateToString(Date date, DateFormat formatter) {
        return formatter.format(date);
    }

    public static int getDayOfYear(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.get(Calendar.DAY_OF_YEAR);
    }

    public static int getDayOfMonth(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.get(Calendar.DAY_OF_MONTH);
    }

    public static Date getMidnight(Date date) throws ParseException {
        String sb = getYear(date) + "-" + (getMonth(date) + 1) + "-" + getDayOfMonth(date) + "T" + "00" + ":" + "00" + ":00Z";
        return convertStringToDate(sb);
    }


    public static int getHour(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.get(Calendar.HOUR_OF_DAY);
    }

    public static int getMinute(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.get(Calendar.MINUTE);
    }

    public static int getMonth(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.get(Calendar.MONTH);
    }

    public static int getYear(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        return c.get(Calendar.YEAR);
    }

    public static Date getDateFromDayHoursMinutes(int year, int month, int dayOfMonth, int hour, int minute) throws ParseException {
        StringBuilder sb = new StringBuilder();
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        sb.append(StringUtilsCustom.createStringWithFixedNumberOfInteger(year, 4, '0')).append("-").append(StringUtilsCustom.createStringWithFixedNumberOfInteger(month, 2, '0')).append("-").append(StringUtilsCustom.createStringWithFixedNumberOfInteger(dayOfMonth, 2, '0')).append("T").append(StringUtilsCustom.createStringWithFixedNumberOfInteger(hour, 2, '0')).append(":").append(StringUtilsCustom.createStringWithFixedNumberOfInteger(minute, 2, '0')).append(":00Z");
        return convertStringToDate(sb.toString());
    }

    public static double getTimeDifference(Date d0, Date d1, TimeGranularity granularity) {
        long differenceInMs = d0.getTime() - d1.getTime();
        switch (granularity) {
            case MILLISECOND: {
                return BigDecimal.valueOf(differenceInMs).abs().doubleValue();
            }
            case SECOND: {
                return BigDecimal.valueOf(differenceInMs).divide(BigDecimal.valueOf(1000), new MathContext(4, RoundingMode.HALF_DOWN)).abs().doubleValue();
            }
            case MINUTE: {
                return BigDecimal.valueOf(differenceInMs).divide(BigDecimal.valueOf(1000 * 60), new MathContext(4, RoundingMode.HALF_DOWN)).abs().doubleValue();
            }
            case HOUR: {
                return BigDecimal.valueOf(differenceInMs).divide(BigDecimal.valueOf(1000 * 60 * 60), new MathContext(4, RoundingMode.HALF_DOWN)).abs().doubleValue();
            }
            case DAY: {
                return BigDecimal.valueOf(differenceInMs).divide(BigDecimal.valueOf(1000 * 60 * 60 * 24), new MathContext(4, RoundingMode.HALF_DOWN)).abs().doubleValue();
            }
            default: {
                throw new UnsupportedOperationException("Unable to get difference with granularity " + granularity);
            }
        }
    }

    public static int timeComparator(Date t1, Date t2, boolean asc) {
        if (t1.getTime() == t2.getTime()) {
            return 0;
        }
        if (asc) {
            return t1.before(t2) ? -1 : 1;
        } else {
            return t1.before(t2) ? 1 : -1;
        }
    }

    public static Date getMidnightOfDayOfWeek(DayOfWeek day, Date t0) throws ParseException {
        while (getDayOfWeek(getMidnight(t0)).getValue() != day.getValue()) {
            t0 = addDays(t0, 1);
        }
        t0 = addDays(t0, 1);
        return getMidnight(t0);
    }

    /**
     * Return the time intersection between [bound0, bound1] and [t0, t1].
     * If [t0, t1] is not between [bound0, bound1] the return list will be empty.
     * Otherwise, the return list contains the time intersection represented as
     * a list of 2 elements, sorted by time.
     *
     * @param bound0
     * @param bound1
     * @param t0
     * @param t1
     * @return
     */
    public static List<Date> getRangeTimeIntersection(Date bound0, Date bound1, Date t0, Date t1) {
        if (bound0.after(bound1) || t0.after(t1)) {
            throw new RuntimeException("Input dates are not provided correctly, bound0 must be before bound1" + "and t0 must be before t1");
        }
        if (bound0.after(t0) && bound0.before(t1) && bound1.after(t1)) {
            return List.of(bound0, t1);
        }
        if (bound0.before(t0) && bound1.after(t0) && bound1.before(t1)) {
            return List.of(t0, bound1);
        }
        if (bound0.before(t0) && bound1.after(t1)) {
            return List.of(t0, t1);
        }
        if (bound0.after(t0) && bound1.before(t1)) {
            return List.of(bound0, bound1);
        }
        return List.of();
    }

    /**
     * Return true if there is a time intersection between [b0, b1] and [t0, t1]
     * otherwise is false;
     *
     * @param bound0
     * @param bound1
     * @param t0
     * @param t1
     * @return
     */
    public static boolean rangeTimeIsBetween(Date bound0, Date bound1, Date t0, Date t1) {
        return getRangeTimeIntersection(bound0, bound1, t0, t1).size() >= 2;
    }

    /**
     * Return first and last dates of the reference month
     *
     * @param dateMonth
     * @return
     */
    public static List<Date> getMonthBoundaries(Date dateMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateMonth);
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);

        // Get the first day of the month
        calendar.set(year, month, 1, 0, 0, 0);
        Date startOfMonth = calendar.getTime();

        // Get the last day of the month
        calendar.set(year, month, calendar.getActualMaximum(Calendar.DAY_OF_MONTH), 23, 59, 59);
        Date endOfMonth = calendar.getTime();

        List<Date> monthBoundaries = new ArrayList<>();
        monthBoundaries.add(startOfMonth);
        monthBoundaries.add(endOfMonth);

        return monthBoundaries;
    }

    public enum TimeGranularity {
        DAY, HOUR, MINUTE, SECOND, MILLISECOND
    }
}

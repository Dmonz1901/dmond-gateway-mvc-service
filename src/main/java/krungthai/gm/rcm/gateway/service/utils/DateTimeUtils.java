package krungthai.gm.rcm.gateway.service.utils;


import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

@Slf4j
public class DateTimeUtils {

    public static final String FORMAT_DATE_DEFAULT = "yyyy-MM-dd";
    public static final String FORMAT_DATE_ARGS = "yyyyMMdd";
    public static final String FORMAT_DATE_MAIL = "dd MMM yyyy HH:mm:ss";
    public static final String FORMAT_DATE_MAIL_ERROR = "dd/MM/yyyy HH:mm:ss";
    public static final String FORMAT_DATETIME_HYPHEN = "yyyy-MM-dd HH:mm:ss";
    public static final String FORMAT_DATETIME_ARGS_HYPHEN = "yyyyMMdd HH:mm:ss";
    public static final String FORMAT_DATE_DD_MM_YYYY = "dd/MM/yyyy";
    public static final String FORMAT_DATE_YYYY_MM_DD = "yyyy/MM/dd";
    public static final String FORMAT_VERSION = "yyyyMMddHHmmssSSS";
    public static final String FORMAT_TIME = "HH:mm:ss";
    public static final String ZONE_ID = "Asia/Bangkok";
    public static final TimeZone LOCAL_DEFAULT = TimeZone.getTimeZone(ZONE_ID);

    private DateTimeUtils() {
        throw new IllegalStateException("DateTimeUtils class");
    }

    public static Calendar getCalendar() {
        return Calendar.getInstance(LOCAL_DEFAULT);
    }

    public static Timestamp getCurrentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }

    public static Date getEndDate(Date date) {
        Calendar calendar = getCalendar();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 99);
        return calendar.getTime();
    }

    public static Date getDate() {
        return getDate(0L);
    }

    public static Date getDate(long time) {
        Calendar calendar = getCalendar();
        if (time > 0L) {
            Date date = new Date(time);
            calendar.setTime(date);
        }

        return DateUtils.truncate(calendar.getTime(), 5);
    }

    public static String covertDateToDateString(String date) {
        LocalDate parse = LocalDate.parse(date);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(FORMAT_DATE_DD_MM_YYYY, Locale.ENGLISH);
        return parse.format(formatter);
    }

    public static String getCurrentDateTime(String format) {
        SimpleDateFormat formatter = new SimpleDateFormat(format, Locale.ENGLISH);
        return formatter.format(new Date());
    }

    public static String getCurrentDate() {
        return getCurrentDate(FORMAT_DATE_DEFAULT);
    }

    public static String getCurrentDate(String format) {
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        return formatter.format(new Date());
    }

    public static boolean isValid(LocalTime startTime, LocalTime endTime, LocalTime checkTime) {
        if (startTime.equals(checkTime) || endTime.equals(checkTime)) {
            return true;
        }
        if (checkTime.isAfter(startTime) && checkTime.isBefore(endTime)) {
            return true;
        }
        return checkTime.isAfter(endTime) && checkTime.isBefore(startTime);
    }

    public static boolean isOverlap(LocalTime startTime1, LocalTime endTime1, LocalTime startTime2, LocalTime endTime2) {
        // check period2 into period1
        if (isValid(startTime1, endTime1, startTime2) || isValid(startTime1, endTime1, endTime2)) {
            return true;
        }
        // check period1 into period2
        return isValid(startTime2, endTime2, startTime1) || isValid(startTime2, endTime2, endTime1);
    }

    public static String getString(LocalDate date, String format) {
        if (date == null) {
            return null;
        }
        if (format == null) {
            format = FORMAT_DATE_DEFAULT;
        }
        return date.format(DateTimeFormatter.ofPattern(format));
    }

    public static String getString(LocalDate date) {
        return getString(date, FORMAT_DATE_DEFAULT);
    }

    public static String getString(LocalDateTime date, String format) {
        if (date == null) {
            return null;
        }
        if (format == null) {
            format = FORMAT_DATE_DEFAULT;
        }
        return date.format(DateTimeFormatter.ofPattern(format));
    }

    public static String getString(LocalDateTime date) {
        return getString(date, FORMAT_DATE_DEFAULT);
    }

    public static String convertLocalDateTimeToStringFormat(LocalDateTime localDateTime, String format) {

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            return localDateTime.format(formatter);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        return null;
    }

    public static Date convertLocalDateTimeToDate(LocalDateTime localDateTime) {

        try {
            Date date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
            return date;
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        return null;
    }

    public static String getStringFormat(Date date, String format) {
        if (date == null) {
            return null;
        }
        if (format == null) {
            format = FORMAT_DATE_DEFAULT;
        }

        DateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.format(date);
    }

    public static Date utilDateDiff(Date date, int diff) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, (diff * (-1)));
        return calendar.getTime();
    }

    public static Date localDateToUtilDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.of(ZONE_ID)).toInstant());
    }

    public static LocalDate getLocalDateFromString(String date, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return LocalDate.parse(date, formatter);
    }

    public static Date parseToDate(String date, String format) {
        try {
            SimpleDateFormat fmt = new SimpleDateFormat(format);
            fmt.setLenient(false);  // ปิดการอนุโลมรูปแบบวันที่
            return fmt.parse(date);
        } catch (ParseException ex) {
            log.warn("Argument 0 is required with format date {}", format);
            return null;
        }
    }

    public static Date getCurrentDateToDate() throws ParseException {
        Date date = new Date();
        SimpleDateFormat formatDate = new SimpleDateFormat(FORMAT_DATE_DEFAULT);
        String dateString = formatDate.format(date);
        return formatDate.parse(dateString);
    }

    public static long getLongDate() {
        LocalDateTime localDateTime = LocalDateTime.now();
        ZonedDateTime zdt = ZonedDateTime.of(localDateTime, ZoneId.of(ZONE_ID));
        return zdt.toInstant().toEpochMilli();
    }

    public static String convertChangeStringDateFormat(String date, String format) throws ParseException {
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(DateTimeUtils.FORMAT_DATE_DD_MM_YYYY);
        Date parsedDate = simpleDateFormat2.parse(date);
        simpleDateFormat2 = new SimpleDateFormat(format);
        return simpleDateFormat2.format(parsedDate);
    }

    public static String convertCustomerChangeStringDateFormat(String date, String oldFormat, String newFormat) {
        try {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(oldFormat);
            Date parsedDate = simpleDateFormat2.parse(date);
            simpleDateFormat2 = new SimpleDateFormat(newFormat);
            return simpleDateFormat2.format(parsedDate);
        } catch (ParseException e) {
            log.error("Error parse date message: {}", e.getMessage());
            return date;
        }
    }

    public static long calculateDateDifference(String startDateStr, String endDateStr, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);

        // Parse the input strings to LocalDate
        LocalDate startDate = LocalDate.parse(startDateStr, formatter);
        LocalDate endDate = LocalDate.parse(endDateStr, formatter);

        // Calculate the difference in days
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    public static String getVersion() {
        DateFormat dateFormat = new SimpleDateFormat(FORMAT_VERSION);
        return dateFormat.format(new Date());
    }

}
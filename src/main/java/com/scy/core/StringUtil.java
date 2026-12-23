package com.scy.core;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * StringUtil
 *
 * @author shichunyang
 * Created by shichunyang on 2020/8/14.
 */
public class StringUtil {

    private StringUtil() {
    }

    public static final String NULL = "null";

    public static final String EMPTY = "";

    public static final String SPACE = " ";

    public static final String COLON = ":";

    public static final String ARROW = "=>";

    public static final String POINT = ".";

    public static final String COST = "cost";

    public static final String QUESTION = "?";

    public static final String PERCENT = "%";

    public static final String BR = "</br>";

    public static final String CR = StringUtils.CR;
    public static final String LF = StringUtils.LF;
    public static final String CRLF = CR + LF;
    public static final String CR_LF_REGEX = "[" + CRLF + "]";

    public static final String COMMA = ",";
    public static final Pattern COMMA_PATTERN = Pattern.compile("[,，]+");

    public static final String LINE = "|";
    public static final Pattern LINE_PATTERN = Pattern.compile("[|｜]+");

    public static final String NUMBER_REGEX = "^[+-]?\\d+(\\.\\d+)?$";
    public static final Pattern NUMBER_PATTERN = Pattern.compile(NUMBER_REGEX);

    private static final Pattern LINE_TO_HUMP_PATTERN = Pattern.compile("(_)([a-z])");

    private static final Pattern SPRING_VALUE = Pattern.compile("\\$\\{(.*)}");

    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty() || str.trim().toLowerCase().equals(NULL);
    }

    public static String format(String template, Object... args) {
        return String.format(template, args);
    }

    public static String join(Iterable<?> iterable, String separator) {
        return Joiner.on(separator).skipNulls().join(iterable);
    }

    public static String join(String separator, Object... objects) {
        return Joiner.on(separator).skipNulls().join(objects);
    }

    public static List<String> split(String str, Pattern pattern) {
        return Splitter.on(pattern).trimResults().omitEmptyStrings().splitToList(str);
    }

    public static String replace(String text, String searchString, String replacement) {
        return Strings.CS.replace(text, searchString, replacement);
    }

    public static String replaceIgnoreCase(String text, String searchString, String replacement) {
        return Strings.CI.replace(text, searchString, replacement);
    }

    public static String removeStart(String str, String remove) {
        return Strings.CS.removeStart(str, remove);
    }

    public static String removeStartIgnoreCase(String str, String remove) {
        return Strings.CI.removeStart(str, remove);
    }

    public static String removeEnd(String str, String remove) {
        return Strings.CS.removeEnd(str, remove);
    }

    public static String removeEndIgnoreCase(String str, String remove) {
        return Strings.CI.removeEnd(str, remove);
    }

    public static boolean isNumber(String str) {
        if (StringUtil.isEmpty(str)) {
            return Boolean.FALSE;
        }
        return NUMBER_PATTERN.matcher(str).matches();
    }

    public static String lineToHump(String str) {
        if (StringUtil.isEmpty(str)) {
            return StringUtil.EMPTY;
        }
        str = str.trim().toLowerCase();
        Matcher matcher = LINE_TO_HUMP_PATTERN.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, matcher.group(2).toUpperCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    public static String humpToLine(String str) {
        if (StringUtil.isEmpty(str)) {
            return StringUtil.EMPTY;
        }
        return str.replaceAll("[A-Z]", "_$0").toLowerCase();
    }

    public static String replaceCrLf(String str, String replacement) {
        if (StringUtil.isEmpty(str)) {
            return StringUtil.EMPTY;
        }
        return str.replaceAll(CR_LF_REGEX, replacement);
    }

    public static String parseSpringValue(String value) {
        if (StringUtil.isEmpty(value)) {
            return StringUtil.EMPTY;
        }

        Matcher matcher = SPRING_VALUE.matcher(value);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, matcher.group(1).trim());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    public static String emptyIfNull(String str) {
        return str == null ? EMPTY : str;
    }

    public static String replaceBr(String str) {
        if (StringUtil.isEmpty(str)) {
            return StringUtil.EMPTY;
        }

        return str.replace(SystemUtil.SYSTEM_LINE_BREAK, BR);
    }
}

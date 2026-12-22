package com.scy.core;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.ArrayUtils;

import java.util.Arrays;
import java.util.List;

/**
 * 数组工具类
 *
 * @author shichunyang
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ArrayUtil {

    public static final double[] EMPTY_DOUBLE_ARRAY = ArrayUtils.EMPTY_DOUBLE_ARRAY;

    public static final Double[] EMPTY_DOUBLE_OBJECT_ARRAY = ArrayUtils.EMPTY_DOUBLE_OBJECT_ARRAY;

    public static final int[] EMPTY_INT_ARRAY = ArrayUtils.EMPTY_INT_ARRAY;

    public static final Integer[] EMPTY_INTEGER_OBJECT_ARRAY = ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;

    public static final long[] EMPTY_LONG_ARRAY = ArrayUtils.EMPTY_LONG_ARRAY;

    public static final Long[] EMPTY_LONG_OBJECT_ARRAY = ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;

    public static final Object[] EMPTY_OBJECT_ARRAY = ArrayUtils.EMPTY_OBJECT_ARRAY;

    public static final String[] EMPTY_STRING_ARRAY = ArrayUtils.EMPTY_STRING_ARRAY;

    /**
     * 判断对象是否为数组
     */
    public static boolean isArray(Object arr) {
        return arr != null && arr.getClass().isArray();
    }

    /**
     * 获取数组长度，null 或非数组返回 0
     */
    public static int getLength(Object arr) {
        return isArray(arr) ? ArrayUtils.getLength(arr) : 0;
    }

    /**
     * 判断数组是否为空，null 或非数组返回 true
     */
    public static boolean isEmpty(Object arr) {
        return getLength(arr) == 0;
    }

    /**
     * 返回与原数组共享数据的固定长度列表，不支持增删元素。
     * 传入基本类型数组时，整个数组作为一个元素。
     */
    @SafeVarargs
    @SuppressWarnings("varargs")
    public static <T> List<T> asList(T... elements) {
        return Arrays.asList(elements);
    }
}

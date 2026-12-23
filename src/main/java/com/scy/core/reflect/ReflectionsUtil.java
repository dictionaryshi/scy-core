package com.scy.core.reflect;

import com.scy.core.CollectionUtil;
import com.scy.core.ObjectUtil;
import com.scy.core.spring.ApplicationContextUtil;
import com.scy.core.spring.AutoConfigurationPackageUtil;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;
import org.springframework.aop.framework.Advised;
import org.springframework.aop.support.AopUtils;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;
import org.springframework.util.ReflectionUtils;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;

/**
 * ReflectionsUtil
 *
 * @author shichunyang
 * Created by shichunyang on 2020/9/3.
 */
public class ReflectionsUtil {

    private ReflectionsUtil() {
    }

    public static final String ALL_PACKAGE = CollectionUtil.firstElement(AutoConfigurationPackageUtil.getAutoConfigurationPackage(ApplicationContextUtil.getApplicationContext()));

    public static volatile Reflections classReflections;

    public static volatile Reflections fieldReflections;

    static {
        if (ObjectUtil.isNull(classReflections)) {
            synchronized (ReflectionsUtil.class) {
                if (ObjectUtil.isNull(classReflections)) {
                    classReflections = new Reflections(new ConfigurationBuilder()
                            .setUrls(ClasspathHelper.forPackage(ALL_PACKAGE))
                            .setScanners(Scanners.TypesAnnotated, Scanners.SubTypes));
                }
            }
        }

        if (ObjectUtil.isNull(fieldReflections)) {
            synchronized (ReflectionsUtil.class) {
                if (ObjectUtil.isNull(fieldReflections)) {
                    fieldReflections = new Reflections(new ConfigurationBuilder()
                            .setUrls(ClasspathHelper.forPackage(ALL_PACKAGE))
                            .setScanners(Scanners.FieldsAnnotated));
                }
            }
        }
    }

    public static Set<Class<?>> getTypesAnnotatedWith(final Class<? extends Annotation> annotation) {
        return classReflections.getTypesAnnotatedWith(annotation);
    }

    public static Set<Field> getFieldsAnnotatedWith(final Class<? extends Annotation> annotation) {
        return fieldReflections.getFieldsAnnotatedWith(annotation);
    }

    public static void doWithFields(Class<?> clazz, ReflectionUtils.FieldCallback fieldCallback, @Nullable ReflectionUtils.FieldFilter fieldFilter) {
        ReflectionUtils.doWithFields(clazz, fieldCallback, fieldFilter);
    }

    public static boolean isPublicStaticFinal(Field field) {
        return ReflectionUtils.isPublicStaticFinal(field);
    }

    public static void setField(Object targetObject, String name, @Nullable Object value) {
        Object target = unwrapProxy(targetObject);
        ReflectionUtils.setField(accessibleField(target.getClass(), name), target, value);
    }

    public static void setField(Class<?> targetClass, String name, @Nullable Object value) {
        ReflectionUtils.setField(accessibleField(targetClass, name), null, value);
    }

    @Nullable
    public static Object getField(Object targetObject, String name) {
        Object target = unwrapProxy(targetObject);
        return ReflectionUtils.getField(accessibleField(target.getClass(), name), target);
    }

    @Nullable
    public static Object getField(Class<?> targetClass, String name) {
        return ReflectionUtils.getField(accessibleField(targetClass, name), null);
    }

    private static Field accessibleField(Class<?> targetClass, String name) {
        Field field = ReflectionUtils.findField(targetClass, name);
        if (field == null) {
            throw new IllegalArgumentException("Could not find field '" + name + "' on " + targetClass.getName());
        }
        ReflectionUtils.makeAccessible(field);
        return field;
    }

    // 字段可能声明在被代理对象的父类上，需要先取到实际对象。
    private static Object unwrapProxy(Object target) {
        Assert.notNull(target, "Target object must not be null");
        while (target instanceof Advised && AopUtils.isAopProxy(target)) {
            Object nested;
            try {
                nested = ApplicationContextUtil.getTarget(target);
            } catch (Exception e) {
                throw new IllegalStateException("Failed to unwrap proxied object", e);
            }
            if (nested == null || nested == target) {
                break;
            }
            target = nested;
        }
        return target;
    }

    public static <T> Constructor<T> accessibleConstructor(Class<T> clazz, Class<?>... parameterTypes) throws NoSuchMethodException {
        return ReflectionUtils.accessibleConstructor(clazz, parameterTypes);
    }

    @Nullable
    public static Method findMethod(Class<?> clazz, String name, @Nullable Class<?>... paramTypes) {
        return ReflectionUtils.findMethod(clazz, name, paramTypes);
    }

    @Nullable
    public static Object invokeMethod(Method method, @Nullable Object target, @Nullable Object... args) {
        return ReflectionUtils.invokeMethod(method, target, args);
    }

    public static boolean declaresException(Method method, Class<?> exceptionType) {
        return ReflectionUtils.declaresException(method, exceptionType);
    }

    public static void doWithMethods(Class<?> clazz, ReflectionUtils.MethodCallback methodCallback, @Nullable ReflectionUtils.MethodFilter methodFilter) {
        ReflectionUtils.doWithMethods(clazz, methodCallback, methodFilter);
    }

    public static boolean isObjectMethod(@Nullable Method method) {
        return ReflectionUtils.isObjectMethod(method);
    }

    public static void makeAccessible(Method method) {
        ReflectionUtils.makeAccessible(method);
    }

    @Nullable
    public static Field findField(Class<?> clazz, @Nullable String name, @Nullable Class<?> type) {
        return ReflectionUtils.findField(clazz, name, type);
    }

    public static void makeAccessible(Field field) {
        ReflectionUtils.makeAccessible(field);
    }
}

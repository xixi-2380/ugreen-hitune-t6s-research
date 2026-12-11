package com.jieli.component.utils;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReflectHelper {
    public static Object getFieldValueByName(Object obj, String str) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = obj.getClass().getDeclaredField(str);
        if (declaredField.isAccessible()) {
            return declaredField.get(obj);
        }
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        declaredField.setAccessible(false);
        return obj2;
    }

    public static void invokeMethodByName(Object obj, String str) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (declaredMethod.isAccessible()) {
            declaredMethod.invoke(obj, null);
            return;
        }
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(obj, null);
        declaredMethod.setAccessible(false);
    }

    public static void setFieldValueByName(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = obj.getClass().getDeclaredField(str);
        if (declaredField.isAccessible()) {
            declaredField.set(obj, obj2);
            return;
        }
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
        declaredField.setAccessible(false);
    }
}

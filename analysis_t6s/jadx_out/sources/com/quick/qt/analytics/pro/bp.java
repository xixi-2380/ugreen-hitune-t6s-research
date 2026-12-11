package com.quick.qt.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bp {
    public static bo a(Class<? extends bo> cls, int i3) {
        try {
            return (bo) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i3));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}

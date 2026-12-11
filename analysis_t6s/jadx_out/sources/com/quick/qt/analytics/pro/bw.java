package com.quick.qt.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bw implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<Class<? extends bk>, Map<? extends br, bw>> f24162d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f24164b;
    public final bx c;

    public bw(String str, byte b10, bx bxVar) {
        this.f24163a = str;
        this.f24164b = b10;
        this.c = bxVar;
    }

    public static void a(Class<? extends bk> cls, Map<? extends br, bw> map) {
        f24162d.put(cls, map);
    }

    public static Map<? extends br, bw> a(Class<? extends bk> cls) {
        if (!f24162d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e10.getMessage());
            } catch (InstantiationException e11) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e11.getMessage());
            }
        }
        return f24162d.get(cls);
    }
}

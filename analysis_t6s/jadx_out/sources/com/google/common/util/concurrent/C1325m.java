package com.google.common.util.concurrent;

import com.quick.qt.analytics.pro.az;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1325m extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f22096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f22097b;
    public static final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f22098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f22099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f22100f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C1324l());
        }
        try {
            c = unsafe.objectFieldOffset(AbstractC1327o.class.getDeclaredField(az.aF));
            f22097b = unsafe.objectFieldOffset(AbstractC1327o.class.getDeclaredField("b"));
            f22098d = unsafe.objectFieldOffset(AbstractC1327o.class.getDeclaredField(az.av));
            f22099e = unsafe.objectFieldOffset(C1326n.class.getDeclaredField(az.av));
            f22100f = unsafe.objectFieldOffset(C1326n.class.getDeclaredField("b"));
            f22096a = unsafe;
        } catch (NoSuchFieldException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean a(AbstractC1327o abstractC1327o, C1315c c1315c, C1315c c1315c2) {
        return AbstractC1322j.a(f22096a, abstractC1327o, f22097b, c1315c, c1315c2);
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean b(AbstractC1327o abstractC1327o, Object obj, Object obj2) {
        return AbstractC1323k.a(f22096a, abstractC1327o, f22098d, obj, obj2);
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean c(AbstractC1327o abstractC1327o, C1326n c1326n, C1326n c1326n2) {
        return AbstractC1321i.a(f22096a, abstractC1327o, c, c1326n, c1326n2);
    }

    @Override // com.google.common.util.concurrent.H
    public final C1315c e(AbstractC1327o abstractC1327o) {
        C1315c c1315c;
        C1315c c1315c2 = C1315c.f22087d;
        do {
            c1315c = abstractC1327o.f22108b;
            if (c1315c2 == c1315c) {
                break;
            }
        } while (!a(abstractC1327o, c1315c, c1315c2));
        return c1315c;
    }

    @Override // com.google.common.util.concurrent.H
    public final C1326n f(AbstractC1327o abstractC1327o) {
        C1326n c1326n;
        C1326n c1326n2 = C1326n.c;
        do {
            c1326n = abstractC1327o.c;
            if (c1326n2 == c1326n) {
                break;
            }
        } while (!c(abstractC1327o, c1326n, c1326n2));
        return c1326n;
    }

    @Override // com.google.common.util.concurrent.H
    public final void i(C1326n c1326n, C1326n c1326n2) {
        f22096a.putObject(c1326n, f22100f, c1326n2);
    }

    @Override // com.google.common.util.concurrent.H
    public final void j(C1326n c1326n, Thread thread) {
        f22096a.putObject(c1326n, f22099e, thread);
    }
}

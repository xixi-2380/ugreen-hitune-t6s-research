package com.baidu.location.indoor.mapversion;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Lock f17031a = new ReentrantLock();

    public static synchronized String a(int i3, float[] fArr, long j) {
        String strPhs;
        f17031a.lock();
        strPhs = null;
        try {
            if (c() && fArr != null && fArr.length >= 3) {
                strPhs = IndoorJni.phs(i3, fArr[0], fArr[1], fArr[2], j);
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } catch (Throwable th2) {
                f17031a.unlock();
                throw th2;
            }
        }
        f17031a.unlock();
        return strPhs;
    }

    public static void b() {
        f17031a.lock();
        try {
            IndoorJni.stopPdr();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                f17031a.unlock();
            }
        }
    }

    public static boolean c() {
        return IndoorJni.f17030a;
    }

    public static float d() {
        f17031a.lock();
        try {
            float fPgo = IndoorJni.pgo();
            f17031a.unlock();
            return fPgo;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return -1.0f;
            } finally {
                f17031a.unlock();
            }
        }
    }

    public static void a() {
        f17031a.lock();
        try {
            IndoorJni.startPdr();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                f17031a.unlock();
            }
        }
    }
}

package com.baidu.location.indoor;

import com.baidu.location.indoor.mapversion.IndoorJni;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Lock f17029b = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17028a = false;
    private static boolean c = false;

    public static int a(int i3) {
        if (!a()) {
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f17029b.lock();
        try {
            int inout = IndoorJni.getInout(jCurrentTimeMillis, i3);
            f17029b.unlock();
            return inout;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return -1;
            } finally {
                f17029b.unlock();
            }
        }
    }

    public static String b() {
        if (!a()) {
            return "";
        }
        f17029b.lock();
        try {
            String buildingId = IndoorJni.getBuildingId(System.currentTimeMillis());
            f17029b.unlock();
            return buildingId;
        } catch (Throwable unused) {
            f17029b.unlock();
            return "";
        }
    }

    public static void a(double d10, double d11, float f10, float f11, float f12, double d12, int i3, long j) {
        if (a()) {
            f17029b.lock();
            try {
                IndoorJni.setGps(d10, d11, f10, f11, f12, d12, i3, j);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f17029b.unlock();
                }
            }
        }
    }

    public static String b(int i3) {
        if (!a()) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f17029b.lock();
        try {
            String floor = IndoorJni.getFloor(jCurrentTimeMillis, i3);
            f17029b.unlock();
            return floor;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return "";
            } finally {
                f17029b.unlock();
            }
        }
    }

    public static void a(double d10, double d11, String str, int i3, long j, int i10) {
        if (a()) {
            if (str == null || "".equals(str)) {
                str = "unknow";
            }
            String str2 = str;
            f17029b.lock();
            try {
                IndoorJni.setBleLoc4Scenario(d10, d11, str2, i3, j, i10);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f17029b.unlock();
                }
            }
        }
    }

    public static void a(float f10, long j) {
        if (a()) {
            f17029b.lock();
            try {
                IndoorJni.setBarometers(f10, j);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f17029b.unlock();
                }
            }
        }
    }

    public static boolean a() {
        return IndoorJni.f17030a;
    }
}

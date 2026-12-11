package com.baidu.location.indoor.mapversion.a;

import com.baidu.location.BDLocation;
import com.baidu.location.indoor.f;
import com.baidu.location.indoor.m;
import com.baidu.location.indoor.mapversion.IndoorJni;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Lock f17032a = new ReentrantLock();

    public static boolean a() {
        return IndoorJni.f17030a;
    }

    public static void b() {
        if (a()) {
            f17032a.lock();
            try {
                IndoorJni.initPf();
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f17032a.unlock();
                }
            }
        }
    }

    public static void c() {
        if (a()) {
            f17032a.lock();
            try {
                IndoorJni.resetPf();
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f17032a.unlock();
                }
            }
        }
    }

    public static synchronized boolean a(String str) {
        if (!a()) {
            return false;
        }
        com.baidu.location.indoor.mapversion.b.a.d dVarB = com.baidu.location.indoor.mapversion.b.a.a().b(str);
        double[][] dArrC = com.baidu.location.indoor.mapversion.b.a.a().c(str);
        if (dVarB == null) {
            return false;
        }
        dVarB.a("gcj02");
        short[][] sArr = dVarB.f17056h;
        double d10 = dVarB.a().f17041a;
        double d11 = dVarB.a().f17042b;
        com.baidu.location.indoor.mapversion.b.a.d dVarC = com.baidu.location.indoor.mapversion.b.a.a().c();
        if (dVarC == null) {
            return false;
        }
        double dA = dVarC.a(-dVarB.a().f17043d);
        double dB = dVarC.b(-dVarB.a().f17045f);
        f17032a.lock();
        try {
            com.baidu.location.indoor.mapversion.b.a.C0092a c0092a = dVarB.f17055g;
            IndoorJni.setPfRdnt(str, sArr, d10, d11, (int) c0092a.f17046g, (int) c0092a.f17047h, dA, dB, dVarB.c);
            com.baidu.location.indoor.mapversion.b.a.C0092a c0092a2 = dVarB.f17055g;
            IndoorJni.setPfGeoMap(dArrC, str, (int) c0092a2.f17046g, (int) c0092a2.f17047h);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } catch (Throwable th2) {
                f17032a.unlock();
                throw th2;
            }
        }
        f17032a.unlock();
        return true;
    }

    private static double[] a(double d10, double d11, double d12, double d13, String str, String str2, long j, int i3, String str3) {
        String str4 = str;
        double[] dArr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (a()) {
            if (str4 == null || "".equals(str4)) {
                str4 = "unknow";
            }
            String str5 = str4;
            f17032a.lock();
            try {
                double[] pfBle = IndoorJni.setPfBle(d10, d11, d12, d13, str5, str2, j, i3, str3);
                f17032a.unlock();
                return pfBle;
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f17032a.unlock();
                }
            }
        }
        return dArr;
    }

    public static synchronized double[] a(String str, double d10, double d11, double d12, String str2) {
        if (!a()) {
            return null;
        }
        com.baidu.location.indoor.mapversion.b.a.d dVarC = com.baidu.location.indoor.mapversion.b.a.a().c();
        double[] pfDr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (dVarC != null) {
            f17032a.lock();
            try {
                pfDr = IndoorJni.setPfDr(d11, d12, str2, System.currentTimeMillis());
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } catch (Throwable th2) {
                    f17032a.unlock();
                    throw th2;
                }
            }
            f17032a.unlock();
            if (pfDr[0] == 0.0d) {
                double dC = dVarC.c(pfDr[1]);
                double d13 = dVarC.d(pfDr[2]);
                pfDr[1] = dC;
                pfDr[2] = d13;
            }
        }
        return pfDr;
    }

    public static synchronized double[] a(boolean z10, BDLocation bDLocation) {
        try {
            if (!a()) {
                return null;
            }
            com.baidu.location.indoor.mapversion.b.a.d dVarC = com.baidu.location.indoor.mapversion.b.a.a().c();
            double[] pfWf = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
            if (dVarC != null) {
                double dA = dVarC.a(bDLocation.getLongitude());
                double dB = dVarC.b(bDLocation.getLatitude());
                if (z10) {
                    String strB = m.b(2);
                    if (strB != null || !"".equals(strB)) {
                        strB = strB.split("_")[0];
                    }
                    if (strB == null || "".equals(strB)) {
                        strB = "unknow";
                    }
                    String str = strB;
                    String strE = f.a().e();
                    if (strE == null || "".equals(strE)) {
                        strE = "unknow";
                    }
                    String str2 = strE;
                    str.toUpperCase();
                    int iA = m.a(2);
                    String buildingName = bDLocation.getBuildingName();
                    if (buildingName == null || "".equals(buildingName)) {
                        buildingName = "unknown";
                    }
                    pfWf = a(dA, dB, bDLocation.getRadius(), bDLocation.getAcc(), str, str2, System.currentTimeMillis(), iA, buildingName);
                } else {
                    f17032a.lock();
                    try {
                        pfWf = IndoorJni.setPfWf(dA, dB, 8.0d, System.currentTimeMillis());
                    } catch (Throwable th) {
                        try {
                            th.printStackTrace();
                        } catch (Throwable th2) {
                            f17032a.unlock();
                            throw th2;
                        }
                    }
                    f17032a.unlock();
                }
                if (pfWf[0] == 0.0d) {
                    double dC = dVarC.c(pfWf[1]);
                    double d10 = dVarC.d(pfWf[2]);
                    pfWf[1] = dC;
                    pfWf[2] = d10;
                }
            }
            return pfWf;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}

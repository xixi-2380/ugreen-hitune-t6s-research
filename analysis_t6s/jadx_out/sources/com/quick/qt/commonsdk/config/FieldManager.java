package com.quick.qt.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FieldManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24651a = "cfgfd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f24652b = b.b();
    private static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f24653d = new Object();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final FieldManager f24654a = new FieldManager();

        private a() {
        }
    }

    public static FieldManager a() {
        return a.f24654a;
    }

    public static boolean allow(String str) {
        synchronized (f24653d) {
            try {
                if (!c) {
                    return false;
                }
                return b.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean b() {
        boolean z10;
        synchronized (f24653d) {
            z10 = c;
        }
        return z10;
    }

    private FieldManager() {
    }

    public void a(Context context) {
        String str;
        String str2 = "1001@3758096383,2147483647,262143,2047";
        String[] strArr = {d.a.class.getName(), d.b.class.getName(), d.c.class.getName(), d.EnumC0128d.class.getName()};
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", "1001@3758096383,2147483647,262143,2047");
        synchronized (f24653d) {
            try {
                Pair<Long, String> pairA = a(strImprintProperty);
                if (((Long) pairA.first).longValue() > 1000 && (str = (String) pairA.second) != null && str.length() > 0) {
                    str2 = str;
                }
                String[] strArrSplit = str2.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    g gVar = new g();
                    for (int i3 = 0; i3 < length; i3++) {
                        arrayList.add(gVar);
                        ((e) arrayList.get(i3)).a(strArrSplit[i3], f24652b, d.b(strArr[i3]));
                    }
                }
                c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context, String str) {
        String str2;
        String str3 = "1001@3758096383,2147483647,262143,2047";
        String[] strArr = {d.a.class.getName(), d.b.class.getName(), d.c.class.getName(), d.EnumC0128d.class.getName()};
        synchronized (f24653d) {
            try {
                f24652b.a();
                if (str != null) {
                    Pair<Long, String> pairA = a(str);
                    if (((Long) pairA.first).longValue() > 1000 && (str2 = (String) pairA.second) != null && str2.length() > 0) {
                        str3 = str2;
                    }
                }
                String[] strArrSplit = str3.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    g gVar = new g();
                    for (int i3 = 0; i3 < length; i3++) {
                        arrayList.add(gVar);
                        ((e) arrayList.get(i3)).a(strArrSplit[i3], f24652b, d.b(strArr[i3]));
                    }
                }
                c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Pair<Long, String> a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length >= 2) {
                try {
                    long j = Long.parseLong(strArrSplit[0]);
                    return new Pair<>(Long.valueOf(j), strArrSplit[1]);
                } catch (Throwable unused) {
                }
            }
        }
        return pair;
    }
}

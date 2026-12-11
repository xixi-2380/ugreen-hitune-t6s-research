package org.joda.time.chrono;

import java.lang.ref.WeakReference;
import java.text.DateFormatSymbols;
import java.util.Comparator;
import java.util.Locale;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j[] f36751q = new j[64];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final WeakHashMap f36752r = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f36753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f36754b;
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f36755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f36756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f36757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f36758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TreeMap f36759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TreeMap f36760i;
    public final TreeMap j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f36761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36762m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f36763n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f36764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f36765p;

    public j(Locale locale) {
        this.f36753a = new WeakReference(locale);
        DateFormatSymbols dateFormatSymbolsA = org.joda.time.c.a(locale);
        this.f36754b = dateFormatSymbolsA.getEras();
        String[] weekdays = dateFormatSymbolsA.getWeekdays();
        String[] strArr = new String[8];
        int i3 = 1;
        while (i3 < 8) {
            strArr[i3] = weekdays[i3 < 7 ? i3 + 1 : 1];
            i3++;
        }
        this.c = strArr;
        String[] shortWeekdays = dateFormatSymbolsA.getShortWeekdays();
        String[] strArr2 = new String[8];
        int i10 = 1;
        while (i10 < 8) {
            strArr2[i10] = shortWeekdays[i10 < 7 ? i10 + 1 : 1];
            i10++;
        }
        this.f36755d = strArr2;
        String[] months = dateFormatSymbolsA.getMonths();
        String[] strArr3 = new String[13];
        for (int i11 = 1; i11 < 13; i11++) {
            strArr3[i11] = months[i11 - 1];
        }
        this.f36756e = strArr3;
        String[] shortMonths = dateFormatSymbolsA.getShortMonths();
        String[] strArr4 = new String[13];
        for (int i12 = 1; i12 < 13; i12++) {
            strArr4[i12] = shortMonths[i12 - 1];
        }
        this.f36757f = strArr4;
        this.f36758g = dateFormatSymbolsA.getAmPmStrings();
        Integer[] numArr = new Integer[13];
        for (int i13 = 0; i13 < 13; i13++) {
            numArr[i13] = Integer.valueOf(i13);
        }
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        this.f36759h = treeMap;
        a(treeMap, this.f36754b, numArr);
        if ("en".equals(locale.getLanguage())) {
            treeMap.put("BCE", numArr[0]);
            treeMap.put("CE", numArr[1]);
        }
        TreeMap treeMap2 = new TreeMap(comparator);
        this.f36760i = treeMap2;
        a(treeMap2, this.c, numArr);
        a(treeMap2, this.f36755d, numArr);
        for (int i14 = 1; i14 <= 7; i14++) {
            treeMap2.put(String.valueOf(i14).intern(), numArr[i14]);
        }
        TreeMap treeMap3 = new TreeMap(comparator);
        this.j = treeMap3;
        a(treeMap3, this.f36756e, numArr);
        a(treeMap3, this.f36757f, numArr);
        for (int i15 = 1; i15 <= 12; i15++) {
            treeMap3.put(String.valueOf(i15).intern(), numArr[i15]);
        }
        this.k = c(this.f36754b);
        this.f36761l = c(this.c);
        this.f36762m = c(this.f36755d);
        this.f36763n = c(this.f36756e);
        this.f36764o = c(this.f36757f);
        this.f36765p = c(this.f36758g);
    }

    public static void a(TreeMap treeMap, String[] strArr, Integer[] numArr) {
        int length = strArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            String str = strArr[length];
            if (str != null) {
                treeMap.put(str, numArr[length]);
            }
        }
    }

    public static j b(Locale locale) {
        j jVar;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        int iIdentityHashCode = System.identityHashCode(locale) & 63;
        j[] jVarArr = f36751q;
        j jVar2 = jVarArr[iIdentityHashCode];
        if (jVar2 != null && jVar2.f36753a.get() == locale) {
            return jVar2;
        }
        WeakHashMap weakHashMap = f36752r;
        synchronized (weakHashMap) {
            try {
                jVar = (j) weakHashMap.get(locale);
                if (jVar == null) {
                    jVar = new j(locale);
                    weakHashMap.put(locale, jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        jVarArr[iIdentityHashCode] = jVar;
        return jVar;
    }

    public static int c(String[] strArr) {
        int length;
        int length2 = strArr.length;
        int i3 = 0;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i3;
            }
            String str = strArr[length2];
            if (str != null && (length = str.length()) > i3) {
                i3 = length;
            }
        }
    }
}

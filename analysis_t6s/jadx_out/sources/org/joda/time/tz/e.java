package org.joda.time.tz;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f36913a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.HashMap] */
    public final synchronized String[] a(String str, String str2, Locale locale) {
        String[] strArr;
        String[] strArr2 = null;
        if (locale == null || str == 0) {
            return null;
        }
        try {
            Map map = (Map) this.f36913a.get(locale);
            if (map == null) {
                HashMap map2 = this.f36913a;
                HashMap map3 = new HashMap(7);
                map2.put(locale, map3);
                map = map3;
            }
            ?? map4 = (Map) map.get(str);
            if (map4 == 0) {
                map4 = new HashMap(7);
                map.put(str, map4);
                String[][] zoneStrings = org.joda.time.c.a(Locale.ENGLISH).getZoneStrings();
                int length = zoneStrings.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        strArr = null;
                        break;
                    }
                    strArr = zoneStrings[i3];
                    if (strArr != null && strArr.length == 5 && str.equals(strArr[0])) {
                        break;
                    }
                    i3++;
                }
                for (String[] strArr3 : org.joda.time.c.a(locale).getZoneStrings()) {
                    if (strArr3 != null && strArr3.length == 5 && str.equals(strArr3[0])) {
                        strArr2 = strArr3;
                        break;
                    }
                }
                if (strArr != null && strArr2 != null) {
                    map4.put(strArr[2], new String[]{strArr2[2], strArr2[1]});
                    if (strArr[2].equals(strArr[4])) {
                        map4.put(strArr[4] + "-Summer", new String[]{strArr2[4], strArr2[3]});
                    } else {
                        map4.put(strArr[4], new String[]{strArr2[4], strArr2[3]});
                    }
                }
            }
            return (String[]) map4.get(str2);
        } catch (Throwable th) {
            throw th;
        }
    }
}

package j$.time.format;

import j$.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFormatter f33324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33325b = true;
    public boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f33326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f33327e;

    public u(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f33326d = arrayList;
        this.f33327e = null;
        this.f33324a = dateTimeFormatter;
        arrayList.add(new A());
    }

    public final boolean a(char c, char c10) {
        if (this.f33325b) {
            return c == c10;
        }
        return b(c, c10);
    }

    public final boolean g(CharSequence charSequence, int i3, CharSequence charSequence2, int i10, int i11) {
        if (i3 + i11 <= charSequence.length() && i10 + i11 <= charSequence2.length()) {
            if (this.f33325b) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (charSequence.charAt(i3 + i12) == charSequence2.charAt(i10 + i12)) {
                    }
                }
                return true;
            }
            for (int i13 = 0; i13 < i11; i13++) {
                char cCharAt = charSequence.charAt(i3 + i13);
                char cCharAt2 = charSequence2.charAt(i10 + i13);
                if (cCharAt == cCharAt2 || Character.toUpperCase(cCharAt) == Character.toUpperCase(cCharAt2) || Character.toLowerCase(cCharAt) == Character.toLowerCase(cCharAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(char c, char c10) {
        return c == c10 || Character.toUpperCase(c) == Character.toUpperCase(c10) || Character.toLowerCase(c) == Character.toLowerCase(c10);
    }

    public final A c() {
        ArrayList arrayList = this.f33326d;
        return (A) arrayList.get(arrayList.size() - 1);
    }

    public final Long d(j$.time.temporal.a aVar) {
        return (Long) ((HashMap) c().f33241a).get(aVar);
    }

    public final int f(j$.time.temporal.q qVar, long j, int i3, int i10) {
        Objects.requireNonNull(qVar, "field");
        Long l3 = (Long) ((HashMap) c().f33241a).put(qVar, Long.valueOf(j));
        return (l3 == null || l3.longValue() == j) ? i10 : ~i3;
    }

    public final void e(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        c().f33242b = zoneId;
    }

    public final String toString() {
        return c().toString();
    }
}

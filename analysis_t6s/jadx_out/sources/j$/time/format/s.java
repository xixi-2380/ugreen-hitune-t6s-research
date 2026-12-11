package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class s implements e {
    public static volatile Map.Entry c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Map.Entry f33316d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.f f33317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33318b;

    public m a(u uVar) {
        Set<String> set = j$.time.zone.i.f33431d;
        int size = set.size();
        Map.Entry simpleImmutableEntry = uVar.f33325b ? c : f33316d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = uVar.f33325b ? c : f33316d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        Integer numValueOf = Integer.valueOf(size);
                        m mVar = uVar.f33325b ? new m("", null, null) : new l("", null, null);
                        for (String str : set) {
                            mVar.a(str, str);
                        }
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(numValueOf, mVar);
                        if (uVar.f33325b) {
                            c = simpleImmutableEntry;
                        } else {
                            f33316d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (m) simpleImmutableEntry.getValue();
    }

    public s(j$.time.f fVar, String str) {
        this.f33317a = fVar;
        this.f33318b = str;
    }

    @Override // j$.time.format.e
    public boolean r(w wVar, StringBuilder sb2) {
        ZoneId zoneId = (ZoneId) wVar.b(this.f33317a);
        if (zoneId == null) {
            return false;
        }
        sb2.append(zoneId.p());
        return true;
    }

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        int i10;
        int length = charSequence.length();
        if (i3 > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 == length) {
            return ~i3;
        }
        char cCharAt = charSequence.charAt(i3);
        if (cCharAt == '+' || cCharAt == '-') {
            return b(uVar, charSequence, i3, i3, j.f33294e);
        }
        int i11 = i3 + 2;
        if (length >= i11) {
            char cCharAt2 = charSequence.charAt(i3 + 1);
            if (uVar.a(cCharAt, 'U') && uVar.a(cCharAt2, 'T')) {
                int i12 = i3 + 3;
                if (length >= i12 && uVar.a(charSequence.charAt(i11), 'C')) {
                    return b(uVar, charSequence, i3, i12, j.f33295f);
                }
                return b(uVar, charSequence, i3, i11, j.f33295f);
            }
            if (uVar.a(cCharAt, 'G') && length >= (i10 = i3 + 3) && uVar.a(cCharAt2, 'M') && uVar.a(charSequence.charAt(i11), 'T')) {
                int i13 = i3 + 4;
                if (length >= i13 && uVar.a(charSequence.charAt(i10), '0')) {
                    uVar.e(ZoneId.of("GMT0"));
                    return i13;
                }
                return b(uVar, charSequence, i3, i10, j.f33295f);
            }
        }
        m mVarA = a(uVar);
        ParsePosition parsePosition = new ParsePosition(i3);
        String strC = mVarA.c(charSequence, parsePosition);
        if (strC == null) {
            if (!uVar.a(cCharAt, 'Z')) {
                return ~i3;
            }
            uVar.e(ZoneOffset.UTC);
            return i3 + 1;
        }
        uVar.e(ZoneId.of(strC));
        return parsePosition.getIndex();
    }

    public static int b(u uVar, CharSequence charSequence, int i3, int i10, j jVar) {
        String upperCase = charSequence.subSequence(i3, i10).toString().toUpperCase();
        if (i10 >= charSequence.length()) {
            uVar.e(ZoneId.of(upperCase));
            return i10;
        }
        if (charSequence.charAt(i10) != '0' && !uVar.a(charSequence.charAt(i10), 'Z')) {
            u uVar2 = new u(uVar.f33324a);
            uVar2.f33325b = uVar.f33325b;
            uVar2.c = uVar.c;
            int iZ = jVar.z(uVar2, charSequence, i10);
            try {
                if (iZ < 0) {
                    if (jVar == j.f33294e) {
                        return ~i3;
                    }
                    uVar.e(ZoneId.of(upperCase));
                    return i10;
                }
                uVar.e(ZoneId.I(upperCase, ZoneOffset.b0((int) uVar2.d(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
                return iZ;
            } catch (j$.time.c unused) {
                return ~i3;
            }
        }
        uVar.e(ZoneId.of(upperCase));
        return i10;
    }

    public final String toString() {
        return this.f33318b;
    }
}

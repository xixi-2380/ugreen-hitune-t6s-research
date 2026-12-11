package org.apache.commons.lang3;

import java.lang.reflect.Type;
import java.util.Objects;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Boolean[] f36415a = new Boolean[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Byte[] f36416b = new Byte[0];
    public static final char[] c = new char[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Character[] f36417d = new Character[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Double[] f36418e = new Double[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Float[] f36419f = new Float[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer[] f36420g = new Integer[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Long[] f36421h = new Long[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f36422i = new Object[0];
    public static final Short[] j = new Short[0];
    public static final String[] k = new String[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Type[] f36423l = new Type[0];

    public static void a(Object obj, final String str, final Object... objArr) {
        Objects.requireNonNull(obj, (Supplier<String>) new Supplier() { // from class: org.apache.commons.lang3.k
            @Override // java.util.function.Supplier
            public final Object get() {
                return String.format(str, objArr);
            }
        });
    }

    public static Boolean[] b(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        if (zArr.length == 0) {
            return f36415a;
        }
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i3 = 0; i3 < zArr.length; i3++) {
            boolArr[i3] = zArr[i3] ? Boolean.TRUE : Boolean.FALSE;
        }
        return boolArr;
    }

    public static Byte[] c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f36416b;
        }
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = Byte.valueOf(bArr[i3]);
        }
        return bArr2;
    }

    public static Character[] d(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length == 0) {
            return f36417d;
        }
        Character[] chArr = new Character[cArr.length];
        for (int i3 = 0; i3 < cArr.length; i3++) {
            chArr[i3] = Character.valueOf(cArr[i3]);
        }
        return chArr;
    }

    public static Double[] e(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return f36418e;
        }
        Double[] dArr2 = new Double[dArr.length];
        for (int i3 = 0; i3 < dArr.length; i3++) {
            dArr2[i3] = Double.valueOf(dArr[i3]);
        }
        return dArr2;
    }

    public static Float[] f(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return f36419f;
        }
        Float[] fArr2 = new Float[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            fArr2[i3] = Float.valueOf(fArr[i3]);
        }
        return fArr2;
    }

    public static Integer[] g(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        if (iArr.length == 0) {
            return f36420g;
        }
        Integer[] numArr = new Integer[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            numArr[i3] = Integer.valueOf(iArr[i3]);
        }
        return numArr;
    }

    public static Long[] h(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        if (jArr.length == 0) {
            return f36421h;
        }
        Long[] lArr = new Long[jArr.length];
        for (int i3 = 0; i3 < jArr.length; i3++) {
            lArr[i3] = Long.valueOf(jArr[i3]);
        }
        return lArr;
    }

    public static Short[] i(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        if (sArr.length == 0) {
            return j;
        }
        Short[] shArr = new Short[sArr.length];
        for (int i3 = 0; i3 < sArr.length; i3++) {
            shArr[i3] = Short.valueOf(sArr[i3]);
        }
        return shArr;
    }
}

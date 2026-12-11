package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f14634e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f14636b;
    public String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f14637d;

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            f14634e[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = f14634e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract JsonReader$Token B();

    public final void C(int i3) {
        int i10 = this.f14635a;
        int[] iArr = this.f14636b;
        if (i10 == iArr.length) {
            if (i10 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f14636b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f14637d;
            this.f14637d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f14636b;
        int i11 = this.f14635a;
        this.f14635a = i11 + 1;
        iArr3[i11] = i3;
    }

    public abstract int F(a aVar);

    public abstract void J();

    public abstract void a();

    public abstract void b0();

    public abstract void c();

    public final void c0(String str) throws JsonEncodingException {
        StringBuilder sbR = D0.c.r(str, " at path ");
        sbR.append(getPath());
        throw new JsonEncodingException(sbR.toString());
    }

    public abstract void d();

    public final String getPath() {
        int i3 = this.f14635a;
        int[] iArr = this.f14636b;
        String[] strArr = this.c;
        int[] iArr2 = this.f14637d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i10 = 0; i10 < i3; i10++) {
            int i11 = iArr[i10];
            if (i11 == 1 || i11 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i10]);
                sb2.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb2.append('.');
                String str = strArr[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public abstract void l();

    public abstract boolean m();

    public abstract boolean n();

    public abstract double r();

    public abstract int v();

    public abstract String w();
}

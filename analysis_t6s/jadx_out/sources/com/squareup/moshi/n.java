package com.squareup.moshi;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25993b;
    public String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f25994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25996f;

    public abstract JsonReader$Token B();

    public final void C(int i3) {
        int i10 = this.f25992a;
        int[] iArr = this.f25993b;
        if (i10 == iArr.length) {
            if (i10 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f25993b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f25994d;
            this.f25994d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f25993b;
        int i11 = this.f25992a;
        this.f25992a = i11 + 1;
        iArr3[i11] = i3;
    }

    public abstract int F(com.airbnb.lottie.parser.moshi.a aVar);

    public abstract int J(com.airbnb.lottie.parser.moshi.a aVar);

    public abstract void a();

    public abstract void b0();

    public abstract void c();

    public abstract void c0();

    public abstract void d();

    public final void d0(String str) throws JsonEncodingException {
        StringBuilder sbR = D0.c.r(str, " at path ");
        sbR.append(getPath());
        throw new JsonEncodingException(sbR.toString());
    }

    public final String getPath() {
        return C.c(this.f25992a, this.f25993b, this.c, this.f25994d);
    }

    public abstract void l();

    public abstract boolean m();

    public abstract double n();

    public abstract int r();

    public abstract void v();

    public abstract String w();
}

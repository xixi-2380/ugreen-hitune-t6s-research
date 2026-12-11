package p279x5;

import com.google.zxing.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f38409b;
    public final g[] c;

    public c(int i3, int i10, int i11, int i12, int[] iArr) {
        this.f38408a = i3;
        this.f38409b = iArr;
        float f10 = i12;
        this.c = new g[]{new g(i10, f10), new g(i11, f10)};
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && this.f38408a == ((c) obj).f38408a;
    }

    public final int hashCode() {
        return this.f38408a;
    }
}

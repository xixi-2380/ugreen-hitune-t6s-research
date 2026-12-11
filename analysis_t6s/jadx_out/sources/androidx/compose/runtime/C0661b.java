package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0661b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10676a;

    public C0661b(int i3) {
        this.f10676a = i3;
    }

    public final boolean a() {
        return this.f10676a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{ location = ");
        return androidx.compose.foundation.text.o.p(sb2, this.f10676a, " }");
    }
}

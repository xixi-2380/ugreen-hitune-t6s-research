package androidx.compose.ui.semantics;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f12104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f12105b;
    public final boolean c;

    public i(p051dc.a aVar, p051dc.a aVar2, boolean z10) {
        this.f12104a = aVar;
        this.f12105b = aVar2;
        this.c = z10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ScrollAxisRange(value=");
        sb2.append(((Number) this.f12104a.invoke()).floatValue());
        sb2.append(", maxValue=");
        sb2.append(((Number) this.f12105b.invoke()).floatValue());
        sb2.append(", reverseScrolling=");
        return d1.u(sb2, this.c, ')');
    }
}

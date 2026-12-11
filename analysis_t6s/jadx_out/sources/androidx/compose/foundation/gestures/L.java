package androidx.compose.foundation.gestures;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends androidx.compose.ui.o implements androidx.compose.ui.modifier.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8447n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.compose.ui.modifier.i f8448o = ve.a.M(new Pair(W.f8471d, Boolean.TRUE));

    public L(boolean z10) {
        this.f8447n = z10;
    }

    @Override // androidx.compose.ui.modifier.e
    public final p195p6.a C() {
        return this.f8447n ? this.f8448o : androidx.compose.ui.modifier.b.f11534e;
    }
}

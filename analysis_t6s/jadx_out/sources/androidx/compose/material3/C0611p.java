package androidx.compose.material3;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.material3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0611p implements androidx.compose.foundation.layout.U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.Q0 f10387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.Q0 f10388b;

    public C0611p(androidx.compose.runtime.Q0 q3, androidx.compose.runtime.Q0 q6) {
        this.f10387a = q3;
        this.f10388b = q6;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float a() {
        return ((Number) this.f10387a.getValue()).floatValue() * AbstractC0646w2.f10534e;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float b(LayoutDirection layoutDirection) {
        return 0;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float c(LayoutDirection layoutDirection) {
        return 0;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float d() {
        return ((Number) this.f10387a.getValue()).floatValue() * ((T.e) this.f10388b.getValue()).f4783a;
    }
}

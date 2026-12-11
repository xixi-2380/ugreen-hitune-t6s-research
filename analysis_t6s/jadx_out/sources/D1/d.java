package D1;

import java.util.List;
import p298z1.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f798b;

    public d(b bVar, b bVar2) {
        this.f797a = bVar;
        this.f798b = bVar2;
    }

    @Override // D1.g
    public final p298z1.d L0() {
        return new m(this.f797a.L0(), this.f798b.L0());
    }

    @Override // D1.g
    public final List P0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // D1.g
    public final boolean R0() {
        return this.f797a.R0() && this.f798b.R0();
    }
}

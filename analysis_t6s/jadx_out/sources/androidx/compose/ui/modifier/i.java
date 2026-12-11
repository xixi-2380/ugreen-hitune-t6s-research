package androidx.compose.ui.modifier;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends p195p6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f11541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f11542f = C0663c.J(null, T.f10671f);

    public i(h hVar) {
        this.f11541e = hVar;
    }

    @Override // p195p6.a
    public final boolean k(h hVar) {
        return hVar == this.f11541e;
    }

    @Override // p195p6.a
    public final Object r(h hVar) {
        if (hVar != this.f11541e) {
            throw new IllegalStateException("Check failed.");
        }
        Object value = this.f11542f.getValue();
        if (value == null) {
            return null;
        }
        return value;
    }
}

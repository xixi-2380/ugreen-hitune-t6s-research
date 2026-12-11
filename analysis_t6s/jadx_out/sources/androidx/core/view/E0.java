package androidx.core.view;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class E0 extends D0 {
    public E0(L0 l3, WindowInsets windowInsets) {
        super(l3, windowInsets);
    }

    @Override // androidx.core.view.I0
    public L0 a() {
        return L0.g(null, this.c.consumeDisplayCutout());
    }

    @Override // androidx.core.view.C0, androidx.core.view.I0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E0)) {
            return false;
        }
        E0 e10 = (E0) obj;
        return Objects.equals(this.c, e10.c) && Objects.equals(this.f12695g, e10.f12695g) && C0.C(this.f12696h, e10.f12696h);
    }

    @Override // androidx.core.view.I0
    public C0885m f() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0885m(displayCutout);
    }

    @Override // androidx.core.view.I0
    public int hashCode() {
        return this.c.hashCode();
    }

    public E0(L0 l3, E0 e10) {
        super(l3, e10);
    }
}

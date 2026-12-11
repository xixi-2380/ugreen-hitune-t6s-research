package androidx.core.view;

import B4.C0165e;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class M0 extends AbstractC0880j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Window f12716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.b f12717f;

    public M0(Window window, G1.b bVar) {
        this.f12716e = window;
        this.f12717f = bVar;
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void e(int i3) {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i3 & i10) != 0) {
                if (i10 == 1) {
                    n(4);
                } else if (i10 == 2) {
                    n(2);
                } else if (i10 == 8) {
                    ((C0165e) this.f12717f.f2102b).M();
                }
            }
        }
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final boolean g() {
        return (this.f12716e.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void j(boolean z10) {
        if (!z10) {
            o(8192);
            return;
        }
        Window window = this.f12716e;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        n(8192);
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void l() {
        this.f12716e.getDecorView().setTag(356039078, 2);
        o(2048);
        n(4096);
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void m(int i3) {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i3 & i10) != 0) {
                if (i10 == 1) {
                    o(4);
                    this.f12716e.clearFlags(1024);
                } else if (i10 == 2) {
                    o(2);
                } else if (i10 == 8) {
                    ((C0165e) this.f12717f.f2102b).R();
                }
            }
        }
    }

    public final void n(int i3) {
        View decorView = this.f12716e.getDecorView();
        decorView.setSystemUiVisibility(i3 | decorView.getSystemUiVisibility());
    }

    public final void o(int i3) {
        View decorView = this.f12716e.getDecorView();
        decorView.setSystemUiVisibility((~i3) & decorView.getSystemUiVisibility());
    }
}

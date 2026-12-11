package androidx.core.view;

import B4.C0165e;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class O0 extends AbstractC0880j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsController f12723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.b f12724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Window f12725g;

    public O0(Window window, G1.b bVar) {
        this.f12723e = window.getInsetsController();
        this.f12724f = bVar;
        this.f12725g = window;
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void e(int i3) {
        if ((i3 & 8) != 0) {
            ((C0165e) this.f12724f.f2102b).M();
        }
        this.f12723e.hide(i3 & (-9));
    }

    @Override // androidx.core.view.AbstractC0880j0
    public boolean g() {
        this.f12723e.setSystemBarsAppearance(0, 0);
        return (this.f12723e.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void i(boolean z10) {
        Window window = this.f12725g;
        if (z10) {
            if (window != null) {
                n(16);
            }
            this.f12723e.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                o(16);
            }
            this.f12723e.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void j(boolean z10) {
        Window window = this.f12725g;
        if (z10) {
            if (window != null) {
                n(8192);
            }
            this.f12723e.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                o(8192);
            }
            this.f12723e.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // androidx.core.view.AbstractC0880j0
    public void l() {
        Window window = this.f12725g;
        if (window == null) {
            this.f12723e.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        o(2048);
        n(4096);
    }

    @Override // androidx.core.view.AbstractC0880j0
    public final void m(int i3) {
        if ((i3 & 8) != 0) {
            ((C0165e) this.f12724f.f2102b).R();
        }
        this.f12723e.show(i3 & (-9));
    }

    public final void n(int i3) {
        View decorView = this.f12725g.getDecorView();
        decorView.setSystemUiVisibility(i3 | decorView.getSystemUiVisibility());
    }

    public final void o(int i3) {
        View decorView = this.f12725g.getDecorView();
        decorView.setSystemUiVisibility((~i3) & decorView.getSystemUiVisibility());
    }
}

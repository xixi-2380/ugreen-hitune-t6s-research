package androidx.appcompat.widget;

import androidx.core.view.InterfaceC0884l0;

/* JADX INFO: renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0311a implements InterfaceC0884l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7789b;
    public final Object c;

    public C0311a(kotlin.reflect.jvm.internal.impl.types.A a2, int i3, boolean z10) {
        this.c = a2;
        this.f7788a = i3;
        this.f7789b = z10;
    }

    @Override // androidx.core.view.InterfaceC0884l0
    public void onAnimationCancel() {
        this.f7789b = true;
    }

    @Override // androidx.core.view.InterfaceC0884l0
    public void onAnimationEnd() {
        if (this.f7789b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f7553f = null;
        super/*android.view.View*/.setVisibility(this.f7788a);
    }

    @Override // androidx.core.view.InterfaceC0884l0
    public void onAnimationStart() {
        super/*android.view.View*/.setVisibility(0);
        this.f7789b = false;
    }

    public C0311a(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
        this.f7789b = false;
    }
}

package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p167n.AbstractC2150b;

/* JADX INFO: renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0332j extends AbstractViewOnTouchListenerC0360x0 {
    public final /* synthetic */ int j = 1;
    public final /* synthetic */ View k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0332j(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.k = actionMenuItemView;
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0360x0
    public final p167n.z b() {
        C0326g c0326g;
        switch (this.j) {
            case 0:
                C0326g c0326g2 = ((C0334k) this.k).f7884a.f7905t;
                if (c0326g2 == null) {
                    return null;
                }
                return c0326g2.a();
            default:
                AbstractC2150b abstractC2150b = ((ActionMenuItemView) this.k).f7518f;
                if (abstractC2150b == null || (c0326g = ((C0328h) abstractC2150b).f7861a.f7906u) == null) {
                    return null;
                }
                return c0326g.a();
        }
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0360x0
    public final boolean c() {
        p167n.z zVarB;
        switch (this.j) {
            case 0:
                ((C0334k) this.k).f7884a.n();
                return true;
            default:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.k;
                p167n.i iVar = actionMenuItemView.f7516d;
                return iVar != null && iVar.b(actionMenuItemView.f7514a) && (zVarB = b()) != null && zVarB.isShowing();
        }
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0360x0
    public boolean d() {
        switch (this.j) {
            case 0:
                C0338m c0338m = ((C0334k) this.k).f7884a;
                if (c0338m.f7907v != null) {
                    return false;
                }
                c0338m.l();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0332j(C0334k c0334k, C0334k c0334k2) {
        super(c0334k2);
        this.k = c0334k;
    }
}

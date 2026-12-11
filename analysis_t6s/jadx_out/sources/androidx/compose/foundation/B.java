package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.InterfaceC0735s;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B extends Ac.c implements androidx.compose.ui.draw.e {
    public final C0416d c;

    public B(C0416d c0416d, Function1 function1) {
        super(function1, 6);
        this.c = c0416d;
    }

    @Override // Ac.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.c, ((B) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // androidx.compose.ui.draw.e
    public final void k(androidx.compose.ui.node.D d10) {
        boolean zG;
        d10.a();
        C0416d c0416d = this.c;
        b0 b0Var = c0416d.f8406a;
        EdgeEffect edgeEffect = c0416d.f8408d;
        EdgeEffect edgeEffect2 = c0416d.f8410f;
        EdgeEffect edgeEffect3 = c0416d.c;
        EdgeEffect edgeEffect4 = c0416d.f8409e;
        EdgeEffect edgeEffect5 = c0416d.f8413i;
        EdgeEffect edgeEffect6 = c0416d.k;
        EdgeEffect edgeEffect7 = c0416d.f8412h;
        EdgeEffect edgeEffect8 = c0416d.j;
        if (F.f.e(c0416d.f8418p)) {
            return;
        }
        InterfaceC0735s interfaceC0735sB0 = d10.f11578a.f2093b.B0();
        c0416d.f8414l = c0416d.f8415m.k();
        Canvas canvasA = AbstractC0722e.a(interfaceC0735sB0);
        if (AbstractC0446i.h(edgeEffect8) != CropImageView.DEFAULT_ASPECT_RATIO) {
            c0416d.h(d10, edgeEffect8, canvasA);
            edgeEffect8.finish();
        }
        if (edgeEffect4.isFinished()) {
            zG = false;
        } else {
            zG = c0416d.g(d10, edgeEffect4, canvasA);
            AbstractC0446i.j(edgeEffect8, AbstractC0446i.h(edgeEffect4));
        }
        if (AbstractC0446i.h(edgeEffect7) != CropImageView.DEFAULT_ASPECT_RATIO) {
            c0416d.f(d10, edgeEffect7, canvasA);
            edgeEffect7.finish();
        }
        if (!edgeEffect3.isFinished()) {
            int iSave = canvasA.save();
            canvasA.translate(CropImageView.DEFAULT_ASPECT_RATIO, d10.k0(b0Var.f8398b.f8667b));
            boolean zDraw = edgeEffect3.draw(canvasA);
            canvasA.restoreToCount(iSave);
            zG = zDraw || zG;
            AbstractC0446i.j(edgeEffect7, AbstractC0446i.h(edgeEffect3));
        }
        if (AbstractC0446i.h(edgeEffect6) != CropImageView.DEFAULT_ASPECT_RATIO) {
            c0416d.g(d10, edgeEffect6, canvasA);
            edgeEffect6.finish();
        }
        if (!edgeEffect2.isFinished()) {
            zG = c0416d.h(d10, edgeEffect2, canvasA) || zG;
            AbstractC0446i.j(edgeEffect6, AbstractC0446i.h(edgeEffect2));
        }
        if (AbstractC0446i.h(edgeEffect5) != CropImageView.DEFAULT_ASPECT_RATIO) {
            int iSave2 = canvasA.save();
            canvasA.translate(CropImageView.DEFAULT_ASPECT_RATIO, d10.k0(b0Var.f8398b.f8667b));
            edgeEffect5.draw(canvasA);
            canvasA.restoreToCount(iSave2);
            edgeEffect5.finish();
        }
        if (!edgeEffect.isFinished()) {
            boolean z10 = c0416d.f(d10, edgeEffect, canvasA) || zG;
            AbstractC0446i.j(edgeEffect5, AbstractC0446i.h(edgeEffect));
            zG = z10;
        }
        if (zG) {
            c0416d.i();
        }
    }

    @Override // Ac.c
    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.c + ')';
    }
}

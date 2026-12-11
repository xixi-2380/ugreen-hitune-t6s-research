package androidx.compose.ui.text.platform;

import C4.u;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.Y;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f12384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.text.style.i f12385b;
    public V c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G.f f12386d;

    public d(float f10) {
        super(1);
        ((TextPaint) this).density = f10;
        this.f12384a = new u(this);
        this.f12385b = androidx.compose.ui.text.style.i.f12414b;
        this.c = V.f11146d;
    }

    public final void a(AbstractC0734q abstractC0734q, long j, float f10) {
        boolean z10 = abstractC0734q instanceof Y;
        u uVar = this.f12384a;
        if ((z10 && ((Y) abstractC0734q).f11159a != C0737u.f11263f) || ((abstractC0734q instanceof U) && j != F.f.c)) {
            abstractC0734q.a(Float.isNaN(f10) ? ((Paint) uVar.f638b).getAlpha() / 255.0f : p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), j, uVar);
        } else if (abstractC0734q == null) {
            uVar.t(null);
        }
    }

    public final void b(G.f fVar) {
        if (fVar == null || kotlin.jvm.internal.h.b(this.f12386d, fVar)) {
            return;
        }
        this.f12386d = fVar;
        boolean zEquals = fVar.equals(G.h.f2096a);
        u uVar = this.f12384a;
        if (zEquals) {
            uVar.y(0);
            return;
        }
        if (fVar instanceof G.i) {
            uVar.y(1);
            Paint paint = (Paint) uVar.f638b;
            G.i iVar = (G.i) fVar;
            uVar.x(iVar.f2097a);
            paint.setStrokeMiter(iVar.f2098b);
            uVar.v(iVar.f2099d);
            uVar.u(iVar.c);
            paint.setPathEffect(null);
        }
    }

    public final void c(V v3) {
        if (v3 == null || kotlin.jvm.internal.h.b(this.c, v3)) {
            return;
        }
        this.c = v3;
        if (v3.equals(V.f11146d)) {
            clearShadowLayer();
            return;
        }
        V v8 = this.c;
        float f10 = v8.c;
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = Float.MIN_VALUE;
        }
        setShadowLayer(f10, F.c.d(v8.f11148b), F.c.e(this.c.f11148b), C.s(this.c.f11147a));
    }

    public final void d(androidx.compose.ui.text.style.i iVar) {
        if (iVar == null || kotlin.jvm.internal.h.b(this.f12385b, iVar)) {
            return;
        }
        this.f12385b = iVar;
        int i3 = iVar.f12416a;
        setUnderlineText((i3 | 1) == i3);
        int i10 = this.f12385b.f12416a;
        setStrikeThruText((i10 | 2) == i10);
    }
}

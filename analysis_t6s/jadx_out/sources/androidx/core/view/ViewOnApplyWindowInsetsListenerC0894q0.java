package androidx.core.view;

import Y0.C0290p;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.core.view.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0894q0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0888n0 f12781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L0 f12782b;

    public ViewOnApplyWindowInsetsListenerC0894q0(View view, AbstractC0888n0 abstractC0888n0) {
        L0 l0B;
        this.f12781a = abstractC0888n0;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        L0 l0A = X.a(view);
        if (l0A != null) {
            int i3 = Build.VERSION.SDK_INT;
            l0B = (i3 >= 34 ? new A0(l0A) : i3 >= 30 ? new z0(l0A) : i3 >= 29 ? new y0(l0A) : new x0(l0A)).b();
        } else {
            l0B = null;
        }
        this.f12782b = l0B;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f12782b = L0.g(view, windowInsets);
            return r0.i(view, windowInsets);
        }
        L0 l0G = L0.g(view, windowInsets);
        I0 i3 = l0G.f12715a;
        if (this.f12782b == null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            this.f12782b = X.a(view);
        }
        if (this.f12782b == null) {
            this.f12782b = l0G;
            return r0.i(view, windowInsets);
        }
        AbstractC0888n0 abstractC0888n0J = r0.j(view);
        if (abstractC0888n0J != null && Objects.equals(abstractC0888n0J.mDispachedInsets, l0G)) {
            return r0.i(view, windowInsets);
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        L0 l3 = this.f12782b;
        int i10 = 1;
        while (i10 <= 512) {
            p093h0.c cVarG = i3.g(i10);
            p093h0.c cVarG2 = l3.f12715a.g(i10);
            int i11 = cVarG.f30715a;
            int i12 = cVarG.f30717d;
            int i13 = cVarG.c;
            int i14 = cVarG.f30716b;
            int i15 = cVarG2.f30715a;
            int i16 = cVarG2.f30717d;
            int i17 = cVarG2.c;
            int i18 = cVarG2.f30716b;
            boolean z10 = i11 > i15 || i14 > i18 || i13 > i17 || i12 > i16;
            if (z10 != (i11 < i15 || i14 < i18 || i13 < i17 || i12 < i16)) {
                if (z10) {
                    iArr[0] = iArr[0] | i10;
                } else {
                    iArr2[0] = iArr2[0] | i10;
                }
            }
            i10 <<= 1;
            iArr = iArr;
        }
        int i19 = iArr[0];
        int i20 = iArr2[0];
        int i21 = i19 | i20;
        if (i21 == 0) {
            this.f12782b = l0G;
            return r0.i(view, windowInsets);
        }
        L0 l10 = this.f12782b;
        if ((i19 & 8) != 0) {
            interpolator = r0.f12785e;
        } else if ((i20 & 8) != 0) {
            interpolator = r0.f12786f;
        } else if ((i19 & 519) != 0) {
            interpolator = r0.f12787g;
        } else {
            interpolator = (i20 & 519) != 0 ? r0.f12788h : null;
        }
        w0 w0Var = new w0(i21, interpolator, (i21 & 8) != 0 ? 160L : 250L);
        w0Var.f12802a.d(CropImageView.DEFAULT_ASPECT_RATIO);
        ValueAnimator duration = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(w0Var.f12802a.a());
        p093h0.c cVarG3 = i3.g(i21);
        p093h0.c cVarG4 = l10.f12715a.g(i21);
        int iMin = Math.min(cVarG3.f30715a, cVarG4.f30715a);
        int i22 = cVarG3.f30716b;
        int i23 = cVarG4.f30716b;
        int iMin2 = Math.min(i22, i23);
        int i24 = cVarG3.c;
        int i25 = cVarG4.c;
        int iMin3 = Math.min(i24, i25);
        int i26 = cVarG3.f30717d;
        int i27 = cVarG4.f30717d;
        C0886m0 c0886m0 = new C0886m0(p093h0.c.b(iMin, iMin2, iMin3, Math.min(i26, i27)), p093h0.c.b(Math.max(cVarG3.f30715a, cVarG4.f30715a), Math.max(i22, i23), Math.max(i24, i25), Math.max(i26, i27)));
        r0.f(view, w0Var, l0G, false);
        duration.addUpdateListener(new C0890o0(w0Var, l0G, l10, i21, view));
        duration.addListener(new C0290p(w0Var, 2, view));
        D.a(view, new RunnableC0892p0(view, w0Var, c0886m0, duration, 0));
        this.f12782b = l0G;
        return r0.i(view, windowInsets);
    }
}

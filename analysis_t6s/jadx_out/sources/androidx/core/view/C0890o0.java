package androidx.core.view;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: renamed from: androidx.core.view.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0890o0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f12769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L0 f12770b;
    public final /* synthetic */ L0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f12772e;

    public C0890o0(w0 w0Var, L0 l3, L0 l10, int i3, View view) {
        this.f12769a = w0Var;
        this.f12770b = l3;
        this.c = l10;
        this.f12771d = i3;
        this.f12772e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        B0 y0Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        w0 w0Var = this.f12769a;
        v0 v0Var = w0Var.f12802a;
        v0Var.d(animatedFraction);
        L0 l3 = this.f12770b;
        I0 i3 = l3.f12715a;
        float fB = v0Var.b();
        PathInterpolator pathInterpolator = r0.f12785e;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            y0Var = new A0(l3);
        } else if (i10 >= 30) {
            y0Var = new z0(l3);
        } else {
            y0Var = i10 >= 29 ? new y0(l3) : new x0(l3);
        }
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((this.f12771d & i11) == 0) {
                y0Var.c(i11, i3.g(i11));
            } else {
                p093h0.c cVarG = i3.g(i11);
                p093h0.c cVarG2 = this.c.f12715a.g(i11);
                float f10 = 1.0f - fB;
                y0Var.c(i11, L0.e(cVarG, (int) (((double) ((cVarG.f30715a - cVarG2.f30715a) * f10)) + 0.5d), (int) (((double) ((cVarG.f30716b - cVarG2.f30716b) * f10)) + 0.5d), (int) (((double) ((cVarG.c - cVarG2.c) * f10)) + 0.5d), (int) (((double) ((cVarG.f30717d - cVarG2.f30717d) * f10)) + 0.5d)));
            }
        }
        r0.g(this.f12772e, y0Var.b(), Collections.singletonList(w0Var));
    }
}
